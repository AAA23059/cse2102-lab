Setup with:
    pip install flask

Run with: (terminal 1)
    python app.py

Run Unit tests with: (terminal 2)
    python -m unittest -v test_app.py

Curl testing (terminal 2)
    Add subscribers:

        curl -X POST -H "Content-Type: application/json" -d '{"name":"Grace","URI":"http://grace.example.com"}' http://localhost:5000/add-subscriber
        curl -X POST -H "Content-Type: application/json" -d '{"name":"Ada","URI":"http://ada.example.com"}' http://localhost:5000/add-subscriber
        curl -X POST -H "Content-Type: application/json" -d '{"name":"Alan","URI":"http://example.com"}' http://localhost:5000/add-subscriber

List subscribers:

    curl http://localhost:5000/list-subscribers

Delete a subscriber:

    curl -X DELETE -H "Content-Type: application/json" -d '{"name":"Grace"}' http://localhost:5000/delete-subscriber
    curl -X DELETE -H "Content-Type: application/json" -d '{"name":"Bob"}' http://localhost:5000/delete-subscriber   # 404

Update subject & notify everyone:

    curl -X POST -H "Content-Type: application/json" -d '{"subject-update":"buy IBM"}' http://localhost:5000/update-and-notify