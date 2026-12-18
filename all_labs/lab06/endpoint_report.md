# Lab 6: Endpoint report

Base URL: `http://localhost:8081`

| Endpoint | Method | Consumes | Parameter | Returns |
|---|---|---|---|---|
| `/` | GET | – | – | `Good day!` (200 OK) |
| `/say-hi-back` | POST | application/json | `data` (optional, default "Enjoy your day!") | `Echo: <data>` (201 Created) |
| `/email-address-valid` | POST | application/json | `email` (required) | `Email check: <email> is Valid email address.` or `... Invalid email address.` (201 Created) |
| `/password-quality` | POST | application/json | `password` (required) | `Password quality: Weak`, `Medium` or `Strong` (201 Created) |

Example calls

```
curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@ias.edu"
-> Email check: alan@ias.edu is Valid email address.

curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@iasedu"
-> Email check: alan@iasedu is Invalid email address.

curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=abc"
-> Password quality: Weak

curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=Abcdefg1"
-> Password quality: Medium

curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=Abc123!xyzABC"
-> Password quality: Strong


`Content-Type: application/json` header is required otherwise
Spring returns 415 Unsupported Media Type. 
