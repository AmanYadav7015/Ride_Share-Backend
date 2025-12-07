# RideShare Backend - Demo Project

This is a ready-to-run Spring Boot backend for the RideShare mini-project.

## Quick start
1. Unzip and open this folder in IntelliJ as a Maven project.
2. Set Project SDK to **JDK 17** (Temurin/OpenJDK 17) in IntelliJ Project Structure.
3. Reload Maven (right panel -> Maven -> Reload All Maven Projects).
4. Make sure MongoDB is running on `mongodb://localhost:27017`.
5. Run `RideshareApplication` from IntelliJ.

## Default properties
- port: 8081
- jwt.secret: base64 secret included (change in production)

## API endpoints
Register: POST /api/auth/register
Login: POST /api/auth/login
Create ride: POST /api/v1/rides
Driver pending: GET /api/v1/driver/rides/requests
Driver accept: POST /api/v1/driver/rides/{{id}}/accept
Complete ride: POST /api/v1/rides/{{id}}/complete
User rides: GET /api/v1/user/rides

Use the curl commands from your assignment to test.
