import json, os

def save_user(user, path="data/registered_users.json"):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        json.dump(user, f, indent=4)

def load_user(path="data/registered_users.json"):
    with open(path) as f:
        return json.load(f)
