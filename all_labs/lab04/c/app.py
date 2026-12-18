from flask import Flask, request, jsonify


# Define the Flask app
app = Flask(__name__)


def home():
    return "Hello from Flask!"


@app.route('/', methods=['GET'])
def root():
    print("Hello at the root")
    return jsonify({'main endpoint': 'Ack'})


@app.route('/greeting', methods=['GET'])
def greeting():
    data = request.json
    name = data.get('name')
    return jsonify({'message': f'Hello {name}'})


# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
@app.route('/submit', methods=['POST'])
def submit():
    data = request.json
    name = data.get('name')
    address = data.get('address')

    print(f"You entered: Name={name}, Address={address}")

    return jsonify({
        'message': f'You sent name: {name} and address: {address}'
    })


# Find the prime factors of an integer
def trial_division(n):
    factors = []

    # If n is prime, this will eventually add n itself
    while n % 2 == 0:
        factors.append(2)
        n //= 2

    p = 3

    while p * p <= n:
        while n % p == 0:
            factors.append(p)
            n //= p
        p += 2

    if n > 1:
        factors.append(n)

    return factors


# Backend endpoint for factoring an integer
@app.route('/factors', methods=['POST'])
def factors():
    data = request.json
    inINT = data.get('inINT')

    if inINT is None:
        return jsonify({'error': 'inINT is required'}), 400

    if not isinstance(inINT, int):
        return jsonify({'error': 'inINT must be an integer'}), 400

    if inINT <= 0:
        return jsonify({'error': 'inINT must be greater than 0'}), 400

    # Lab example expects 1 at the beginning for non-prime numbers
    result = trial_division(inINT)

    if len(result) > 1:
        result.insert(0, 1)

    return jsonify({
        'inINT': inINT,
        'factors': result
    })


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)