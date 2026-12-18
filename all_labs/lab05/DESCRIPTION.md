I extended the starter Flask server into a REST publish-subscribe publisher. Subscribers (name -> URL) are kept in an in-memory dictionary on the server.

POST /add-subscriber** stores a subscriber (400 if name or URI is missing).
DELETE /delete-subscriber** removes a subscriber by name only (404 if unknown).
GET /list-subscribers** returns every subscriber and URL as JSON.
POST /update-and-notify** saves the new subject and prints a notification line for every subscriber on the backend.


Testing: "test_app.py" has six unittest cases using Flask's test client, covering add, list, delete, validation errors, and notification. I also tested manually with curl in a second terminal. The video shows both.
