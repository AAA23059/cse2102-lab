# Lab 04 Architecture: Flask REST Service

## Diagram

```mermaid
sequenceDiagram
    participant C as Client (curl or unittest)
    participant F as Flask app (c/app.py)
    participant T as trial_division(n)
    C->>F: POST /factors {"inINT": 12}
    F->>F: validate (present, integer, greater than 0)
    alt invalid input
        F-->>C: 400 {"error": ...}
    else valid
        F->>T: trial_division(12)
        T-->>F: [2, 2, 3]
        F->>F: insert 1 at the front if not prime
        F-->>C: 200 {"inINT": 12, "factors": [1, 2, 2, 3]}
    end
```

Other routes: `GET /` returns an acknowledgement, `GET /greeting` returns a greeting for a name in the JSON body, and `POST /submit` echoes a name and address.

## How it fits together

`c/app.py` registers each URL as a route function. The factoring work is in the plain function `trial_division`, which has no knowledge of HTTP. The route function validates the JSON, calls it, and shapes the response. `u/testapp.py` uses Flask's test client to send requests without starting a server.

## Pattern discussion

- **Client-server and request/response.** The client sends an HTTP request and gets a JSON response. No state is kept between requests.
- **Routing (Front Controller by the framework).** Flask receives every request and dispatches it to the matching function by URL and method.
- **Separation of logic from transport.** Keeping `trial_division` separate from the route means the algorithm can be tested without HTTP, and the endpoint only handles validation and JSON.

**Trade-offs:** input is validated by hand in each route, which gets repetitive as endpoints grow. The Flask development server (`debug=True`) is for the lab only and isn't a production setup.
