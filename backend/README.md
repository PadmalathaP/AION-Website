# AION Recruitment Backend

**Owner:** Shyam Prasad (Java Developer)

This Spring Boot service validates and stores recruitment applications before coordinating the fixed INR 500 application fee with Mulayam's payment service.

## Architecture and data

`Controller -> Service -> Repository -> JPA database`

- `Applicant` stores candidate identity, education, experience, and the admin-compatible category/payment summary.
- `RecruitmentApplication` links an applicant to a program and stores the generated reference, CAT_1-CAT_5 category, eligibility state, application state, terms acceptance, and timestamps.
- `ApplicationPayment` stores the backend-controlled amount, gateway order/payment references, state, failure reason, and timestamps.
- The mappings reuse Umesh's `applicants`, `programs`, `faculty`, and `recruiters` names and compatible columns. Shyam-specific normalized records use `recruitment_applications` and `application_payments`.

The application is committed before a payment order can be created. The amount is always `500.00` INR in Java and must also be returned as 50,000 paise by the payment service.

## Eligibility

Categories `CAT_1` through `CAT_5` are accepted. Approved threshold rules have not been supplied, so `DefaultEligibilityService` returns `PENDING_REVIEW` with an explanatory message. It intentionally does not infer rules from landing-page marketing text. Replace that implementation when the project owner supplies final criteria.

## APIs

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/v1/applicants` | Standalone applicant registration |
| POST | `/api/v1/applications` | Validate, save, generate reference, initialize payment |
| GET | `/api/v1/applications/{reference}` | Existing reference lookup |
| GET | `/api/v1/applications/reference/{reference}` | Explicit reference lookup |
| GET | `/api/v1/applications/id/{id}` | ID lookup |
| GET | `/api/v1/applications/{reference}/status` | Application/payment status |
| PUT | `/api/v1/applications/{reference}` | Update a submitted application |
| POST | `/api/v1/applications/check-eligibility` | Evaluate through the centralized eligibility service |
| GET | `/api/v1/applications/{reference}/payment-status` | Payment details/status |
| POST | `/api/v1/applications/{reference}/payments/order` | Create a fixed-fee order through Mulayam's service |
| POST | `/api/v1/applications/{reference}/payments/success` | Verify gateway signature server-to-server and mark paid |
| POST | `/api/v1/applications/{reference}/payments/failure` | Record a failed attempt without deleting the application |
| GET | `/api/v1/programs` | Active programs |
| GET | `/api/v1/faculty` | Active faculty |
| GET | `/api/v1/recruiters` | Active recruiters |

Umesh's existing shared `/api/public/programs`, `/api/public/faculty`, and `/api/public/recruiters` APIs remain unchanged and are not duplicated here. Brochure delivery remains owned by the existing Mulayam/Yatish module.

### Submission example

```json
{
  "applicant": {
    "name": "Shyam Prasad",
    "email": "shyam@example.com",
    "phone": "+919876543210",
    "qualification": "BE CSE",
    "percentage": 82.5,
    "experienceMonths": 12,
    "collegeName": "AION College",
    "department": "CSE"
  },
  "category": "CAT_1",
  "programId": 1,
  "termsAccepted": true
}
```

Successful submission returns an ID, `AION-YYYY-NNNNNNNN` reference, `PENDING_REVIEW` eligibility, `SUBMITTED` application status, `PENDING` payment status, and fee `500.00`.

## Validation and errors

Name, email, phone, qualification, percentage (0-100), experience (0-720 months), category, active program, and accepted terms are validated. Duplicate email/program applications return HTTP 409. Errors use a consistent JSON body with timestamp, status, message, path, and field errors. Gateway failures return HTTP 502 without exposing credentials or stack traces.

Application states are `DRAFT`, `SUBMITTED`, `UNDER_REVIEW`, `APPROVED`, `REJECTED`, and `WITHDRAWN`. Payment states are `PENDING`, `PROCESSING`, `PAID`, `FAILED`, and `REFUNDED`; only the trusted verification path can set `PAID`.

## Configuration

| Variable | Default/purpose |
|---|---|
| `DB_URL` | Persistent local H2; use `jdbc:mysql://localhost:3306/aion_website` for MySQL |
| `DB_USERNAME` / `DB_PASSWORD` | Database credentials; never commit production values |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:5173`; comma-separated trusted origins |
| `PAYMENT_SERVICE_BASE_URL` | `http://127.0.0.1:5000` for Mulayam's Flask service |

MySQL must contain Umesh's schema and the Shyam-specific tables/columns. The current project has no Flyway/Liquibase scripts, so local development uses Hibernate update. Production schema changes require Umesh-approved migrations before setting `ddl-auto=validate`.

## Local commands

```powershell
cd backend
mvn clean test
mvn clean package
mvn spring-boot:run
```

Postman can send the submission JSON above, copy `applicationNumber`, then call the status/order routes. Payment success requires real Razorpay response values and is deliberately not accepted from an unverified status update.

## Integration notes and limitations

- **Roja:** wire the existing form to `POST /api/v1/applications`, then enable payment only after receiving `applicationNumber`; no frontend files were changed by this module.
- **Mulayam:** the Java adapter contract calls `/create_order` and `/verify_payment`; verified order/payment IDs and amount are persisted. The real gateway, credentials, email, and receipt handling remain external.
- **Umesh:** applicant category, fixed fee, payment summary/reference, and shared public table mappings remain compatible. No admin-module code was changed; production migrations for normalized tables/columns require Umesh's approval.
- Exact CAT_1-CAT_5 rules, payment test/live credentials, SMTP credentials, production database credentials, and deployment credentials remain external.
- Swagger/OpenAPI is not exposed because the repository has no existing OpenAPI dependency/configuration.
