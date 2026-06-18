# SeoulMate - Korean Matrimony App in Java

A working Java Spring Boot + Thymeleaf + H2 database matrimony app.

## Features
- Register and login
- Profile creation with profile picture upload
- Profile edit
- Match suggestions with compatibility score
- View detailed profile
- Send interest request
- Accept/reject interest requests
- Admin dashboard
- Verify profile badge
- Family approved badge
- Good responsive UI
- Seeded demo users

## Run
```bash
mvn spring-boot:run
```
Open: http://localhost:8080

## Demo login
Admin:
- email: admin@seoulmate.com
- password: admin123

Users:
- minji@example.com / 1234
- arjun@example.com / 1234
- jiho@example.com / 1234

## Database
H2 file database is stored in ./data/seoulmate-db
H2 Console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:file:./data/seoulmate-db
Username: sa
Password: blank

## Profile Pictures
Users can upload images in Register/Edit Profile. Uploaded files are saved to `/uploads` and served from `/uploads/...`.
