# Payment Gateway + Brochure Download + Auto-Email Module

**Owner:** Mulayam Yadav (Python Developer)
**Part of:** AION Website — Recruitment Landing Page fee flow

This module handles the ₹500 application fee payment (Razorpay), the brochure PDF download, and the auto-confirmation email sent after a successful payment.

---

## Setup (for anyone integrating with this module)

1. Install dependencies:
   ```
   pip install -r requirements.txt
   ```
2. Copy `.env.example` to a new file named `.env` in this folder, and fill in real values (ask Mulayam for the test Razorpay keys and Gmail credentials, or use your own test credentials):
   ```
   RAZORPAY_KEY_ID=your_razorpay_test_key_id
   RAZORPAY_KEY_SECRET=your_razorpay_test_key_secret
   GMAIL_ADDRESS=your_gmail_address
   GMAIL_APP_PASSWORD=your_gmail_app_password
   ```
3. Run the server:
   ```
   python app.py
   ```
   By default it runs on `http://127.0.0.1:5000`.

**Never commit your `.env` file.** It's already excluded via `.gitignore`.

---

## Endpoints

### `POST /create_order`
Creates a fixed ₹500 Razorpay order (amount is hardcoded server-side for security — don't rely on frontend-supplied amounts).

**Request body:** none needed.

**Response (200):**
```json
{
  "id": "order_XXXXXXXXXXXX",
  "amount": 50000,
  "currency": "INR",
  "status": "created",
  ...
}
```
Use the `id` field as `order_id` when opening the Razorpay Checkout popup on the frontend.

---

### `POST /verify_payment`
Verifies a completed Razorpay payment using signature verification (cryptographically confirms the payment is genuine, not just claimed by the frontend). On success, also builds a receipt and **automatically sends a confirmation email** if an applicant email was captured during checkout.

**Request body:**
```json
{
  "razorpay_order_id": "order_XXXXXXXXXXXX",
  "razorpay_payment_id": "pay_XXXXXXXXXXXX",
  "razorpay_signature": "generated_by_razorpay"
}
```
These three values come directly from Razorpay's own checkout response (the `handler` callback) — no need to construct them yourself.

**Success response (200):**
```json
{
  "status": "success",
  "payment_id": "pay_XXXXXXXXXXXX",
  "order_id": "order_XXXXXXXXXXXX",
  "amount_paid": 500,
  "method": "card",
  "email": "applicant@example.com",
  "contact": "9999999999"
}
```

**Failure response (400):**
```json
{
  "error": "Payment verification failed"
}
```

**Important:** Always check `data.status === "success"` specifically on the frontend — don't rely on just getting a 200 response.

---

### `GET /download_brochure`
Downloads the AION brochure PDF directly as an attachment.

**Request:** no body or params needed — just call the URL directly (works as a plain link/href too, not just via `fetch`).

**Response:** the PDF file itself, triggering a browser download.

---

## Integration Notes

- **For the payment button (Recruitment Landing Page):**
  1. Call `POST /create_order` to get an order ID.
  2. Open the Razorpay Checkout popup using that order ID (Razorpay's official `checkout.js` widget — ask Mulayam for a reference snippet if needed).
  3. **Include the applicant's email in the checkout `prefill` field** — this is what allows the confirmation email to be sent automatically. If no email is prefilled, payment still works, but no email is sent.
  4. In the popup's success `handler`, call `POST /verify_payment` with the three values Razorpay provides.

- **For the application form backend:** once `/verify_payment` returns `"status": "success"`, that's confirmed proof of a genuine payment (backed by Razorpay's signature check) — safe to mark the application's payment status as paid, using the returned `payment_id` / `order_id` as reference.

- **For the Admissions page brochure button:** just point the button's link or a `fetch` call at `GET /download_brochure`. No JSON, no headers needed.

- Currently running in **Razorpay TEST mode**. Will switch to live mode once KYC is approved — team will be notified before that switch happens, since live-mode keys will need to be updated in everyone's `.env`.

- CORS is currently open to all origins for ease of development. This should be restricted once the site has a real production domain.

---

## Files in this module

```
app.py                  → Flask app with all three routes
requirements.txt        → Python dependencies
static/brochures/       → Brochure PDF served by /download_brochure
.env.example             → Template for required environment variables (not real secrets)
```
