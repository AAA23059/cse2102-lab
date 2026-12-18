import unittest
import app as pubsub


class PubSubTests(unittest.TestCase):
    def setUp(self):
        pubsub.subscribers.clear()
        pubsub.subject = ""
        self.client = pubsub.app.test_client()

    def add(self, name, uri):
        return self.client.post('/add-subscriber', json={'name': name, 'URI': uri})

    def test_add_and_list(self):
        self.assertEqual(self.add('Grace', 'http://grace.example.com').status_code, 201)
        self.add('Ada', 'http://ada.example.com')
        res = self.client.get('/list-subscribers')
        self.assertEqual(res.status_code, 200)
        self.assertEqual(res.get_json()['subscribers'],
                         {'Grace': 'http://grace.example.com', 'Ada': 'http://ada.example.com'})

    def test_add_missing_fields(self):
        res = self.client.post('/add-subscriber', json={'name': 'Bob'})
        self.assertEqual(res.status_code, 400)

    def test_delete_existing(self):
        self.add('Grace', 'http://grace.example.com')
        res = self.client.delete('/delete-subscriber', json={'name': 'Grace'})
        self.assertEqual(res.status_code, 200)
        self.assertNotIn('Grace', self.client.get('/list-subscribers').get_json()['subscribers'])

    def test_delete_missing(self):
        res = self.client.delete('/delete-subscriber', json={'name': 'Bob'})
        self.assertEqual(res.status_code, 404)

    def test_update_and_notify(self):
        self.add('Grace', 'http://grace.example.com')
        self.add('Alan', 'http://example.com')
        res = self.client.post('/update-and-notify', json={'subject-update': 'buy IBM'})
        self.assertEqual(res.status_code, 200)
        self.assertEqual(sorted(res.get_json()['notified']), ['Alan', 'Grace'])
        self.assertEqual(pubsub.subject, 'buy IBM')

    def test_update_missing_subject(self):
        res = self.client.post('/update-and-notify', json={})
        self.assertEqual(res.status_code, 400)


if __name__ == '__main__':
    unittest.main()
