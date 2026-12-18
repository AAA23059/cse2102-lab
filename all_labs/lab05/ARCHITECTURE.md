# Lab 05 Architecture: REST Publisher-Subscriber

## Diagram

```mermaid
sequenceDiagram
    participant S as Subscriber (curl)
    participant P as Publisher (Flask app.py)
    participant R as subscribers dict (name to URI)
    S->>P: POST /add-subscriber {"name", "URI"}
    P->>R: subscribers[name] = URI
    P-->>S: 201 Added
    S->>P: GET /list-subscribers
    P-->>S: 200 all subscribers
    S->>P: DELETE /delete-subscriber {"name"}
    alt name exists
        P->>R: remove entry
        P-->>S: 200 Deleted
    else unknown name
        P-->>S: 404 not found
    end
    S->>P: POST /update-and-notify {"subject-update": "..."}
    P->>P: store the new subject
    loop each subscriber in registry
        P->>P: notify name at URI
    end
    P-->>S: 200 list of notified names
```

## How it fits together

The server is the publisher. It holds the current subject and a dictionary mapping each subscriber's name to its URI. Four endpoints cover the lifecycle: add, delete, list, and update-and-notify. Missing fields give 400, and deleting an unknown name gives 404. `test_app.py` has six tests using Flask's test client.

## Pattern discussion

- **Publisher-Subscriber (Observer).** Subscribers register interest with the publisher. When the subject changes, the publisher iterates over its registry and notifies every subscriber. Subscribers never poll, and the publisher knows them only by name and URI, so the two sides are loosely coupled.
- **Registry.** The `subscribers` dictionary is the single place that tracks who is listening.
- **REST resource style.** Registration uses POST and DELETE on clear URLs, and failures use standard HTTP status codes.

**Limitations (worth stating honestly):** notification is a printed line on the server, not an HTTP call to the subscriber's URI, and the registry is in memory, so it resets when the server restarts. A production version would POST to each URI, handle failures with retries, and persist subscribers.
