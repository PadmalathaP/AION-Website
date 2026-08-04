import smtplib
from email.mime.text import MIMEText
from email.mime.multipart import MIMEMultipart
from flask import Flask, request , jsonify
import razorpay 
import os
from dotenv import load_dotenv
from flask_cors import CORS
from flask import send_from_directory

load_dotenv()

app = Flask(__name__)
CORS(app)

# Set up the Razorpay client — this is your "connection" to Razorpay's servers
razorpay_client = razorpay.Client(
    auth=(os.getenv("RAZORPAY_KEY_ID"), os.getenv("RAZORPAY_KEY_SECRET")))

@app.route('/create_order', methods=['POST'])
def create_order():
    amount = 500 * 100  # Fixed ₹500 fee, in paise.


    # Create an order in Razorpay
    order_data = {
        "amount": amount,
        "currency": "INR",
        "payment_capture": 1  # Auto-capture payments
    }
    
    try:
        order = razorpay_client.order.create(data=order_data)
        return jsonify(order), 200
    except Exception as e:
        return jsonify({"error": str(e)}), 500


@app.route('/verify_payment', methods=['POST'])
def verify_payment():
    data = request.json


    payment_id = data.get('razorpay_payment_id')
    order_id = data.get('razorpay_order_id')
    signature = data.get('razorpay_signature')

    # Verify the payment signature
    try:
        razorpay_client.utility.verify_payment_signature({
            'razorpay_order_id': order_id,
            'razorpay_payment_id': payment_id,
            'razorpay_signature': signature
        })

         # Fetch full payment details from Razorpay for the receipt
        payment_details = razorpay_client.payment.fetch(payment_id)

        receipt = {
            "status": "success",
            "payment_id": payment_id,
            "order_id": order_id,
            "amount_paid": payment_details['amount'] / 100,  # convert paise back to rupees
            "method": payment_details['method'],
            "email": payment_details.get('email'),
            "contact": payment_details.get('contact')
        }

        applicant_email = payment_details.get('email')
        if applicant_email:
            send_email(applicant_email, payment_id, receipt["amount_paid"])



        return jsonify(receipt), 200
    except razorpay.errors.SignatureVerificationError:
        return jsonify({"error": "Payment verification failed"}), 400

@app.route('/download_brochure', methods=['GET'])
def download_brochure():
    # Implementation for downloading brochure
    return send_from_directory(
        directory='static/brochures',  # Ensure this path is correct
        path='aion_brochure.pdf',  # Replace with your brochure file name
        as_attachment=True
    )

def send_email(to_email, payment_id, amount):
    from_email = os.getenv("GMAIL_ADDRESS")
    password = os.getenv("GMAIL_APP_PASSWORD")

    msg = MIMEMultipart()
    msg['From'] = from_email
    msg['To'] = to_email
    msg['Subject'] = "AION Application Fee - Payment Confirmation"

    body = f"""
    Dear Applicant,

    Your application fee payment has been received successfully.

    Payment ID: {payment_id}
    Amount Paid: ₹{amount}

    Thank you for applying to AION.

    Regards,
    AION Admissions Team
    """

    msg.attach(MIMEText(body, 'plain'))

    try:
        server = smtplib.SMTP('smtp.gmail.com', 587)
        server.starttls()
        server.login(from_email, password)
        text = msg.as_string()
        server.sendmail(from_email, to_email, text)
        server.quit()
        print(f"Email sent to {to_email}")
    except Exception as e:
        print(f"Failed to send email: {e}")

if __name__ == "__main__":
    app.run(debug=True)