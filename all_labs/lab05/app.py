from flask import Flask, request, jsonify

app = Flask(__name__)

# All subscribers live in the publisher server: name -> URI
subscribers = {}
subject = ""


@app.route('/')
def home():
    return "Hello from Flask!"


@app.route('/add-subscriber', methods=['POST'])
def add_subscriber():
    data = request.get_json(silent=True) or {}
    name = data.get('name')
    uri = data.get('URI')
    if not name or not uri:
        return jsonify({'error': "Both 'name' and 'URI' are required"}), 400
    subscribers[name] = uri
    print(f"Added subscriber: Name={name}, Address={uri}")
    return jsonify({'message': f'Added subscriber {name} at {uri}'}), 201


@app.route('/delete-subscriber', methods=['DELETE'])
def delete_subscriber():
    data = request.get_json(silent=True) or {}
    name = data.get('name')
    if not name:
        return jsonify({'error': "'name' is required"}), 400
    if name not in subscribers:
        return jsonify({'error': f'Subscriber {name} not found'}), 404
    del subscribers[name]
    print(f"Deleted subscriber: {name}")
    return jsonify({'message': f'Deleted subscriber {name}'})


@app.route('/list-subscribers', methods=['GET'])
def list_subscribers():
    return jsonify({'subscribers': subscribers})


@app.route('/update-and-notify', methods=['POST'])
def update_and_notify():
    global subject
    data = request.get_json(silent=True) or {}
    new_subject = data.get('subject-update')
    if new_subject is None:
        return jsonify({'error': "'subject-update' is required"}), 400
    subject = new_subject
    print(f"Subject updated to: {subject}")
    for name, uri in subscribers.items():
        print(f"Notifying {name} at {uri} of the new subject: {subject}")
    return jsonify({
        'message': f'You updated subject to: {subject}',
        'notified': list(subscribers.keys()),
    })


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
