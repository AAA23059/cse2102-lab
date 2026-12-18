import unittest
import sys
import os

# Allow this test file to import app.py from the c folder
sys.path.insert(
    0,
    os.path.abspath(os.path.join(os.path.dirname(__file__), '..', 'c'))
)

from app import app


class FlaskTestCase(unittest.TestCase):

    def setUp(self):
        self.client = app.test_client()

    def test_factor_12(self):
        response = self.client.post('/factors', json={'inINT': 12})
        data = response.get_json()

        self.assertEqual(response.status_code, 200)
        self.assertEqual(data['factors'], [1, 2, 2, 3])

    def test_prime_13(self):
        response = self.client.post('/factors', json={'inINT': 13})
        data = response.get_json()

        self.assertEqual(response.status_code, 200)
        self.assertEqual(data['factors'], [13])


if __name__ == '__main__':
    unittest.main()