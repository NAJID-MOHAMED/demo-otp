# demoOTP

This is a Spring Boot application that demonstrates how to implement OTP (One-Time Password) functionality for user registration and verification.

## Technologies Used

*   Java 21
*   Spring Boot
*   Spring Security
*   JPA (Hibernate)
*   H2 Database
*   JWT (JSON Web Tokens)
*   Spring Mail
*   Twilio
*   Lombok
*   Maven

## How to Run

1.  Clone the repository:
    ```bash
    git clone https://github.com/your-username/demo-otp.git
    ```
2.  Navigate to the project directory:
    ```bash
    cd demo-otp
    ```
3.  Run the application using Maven:
    ```bash
    ./mvnw spring-boot:run
    ```
4.  The application will be available at `http://localhost:8080`.

## API Endpoints

### Authentication

*   `POST /api/auth/register`: Register a new user.
    *   **Request Body:** `UserRegistrationRequest`
    *   **Response:** "User registered successfully. Verification OTP sent to email."
*   `POST /api/auth/login`: Authenticate a user and get a JWT token.
    *   **Request Body:** `AuthRequest`
    *   **Response:** `AuthResponse`
*   `POST /api/auth/verify-email`: Verify a user's email using an OTP.
    *   **Request Body:** `OtpVerificationRequest`
    *   **Response:** "Email verified successfully" or "Invalid or expired OTP"
*   `POST /api/auth/resend-email-otp`: Resend the email verification OTP.
    *   **Request Parameter:** `email`
    *   **Response:** "OTP resent successfully"
*   `POST /api/auth/verify-phone`: Verify a user's phone number using an OTP.
    *   **Request Body:** `OtpVerificationRequest`
    *   **Response:** "Phone verified successfully" or "Invalid or expired OTP"
*   `POST /api/auth/initiate-phone-verification`: Initiate phone number verification and send an OTP.
    *   **Request Parameter:** `userId`
    *   **Response:** "OTP sent to phone number"

### Test (for development)

*   `GET /t/g`: Generate a test OTP.
*   `GET /t`: Create an OTP for a user.
    *   **Request Parameters:** `userId`, `otpType`
