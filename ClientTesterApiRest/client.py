import requests
import json

if __name__ == "__main__":
    print("client running\n")

    """gametest1 = {
        "titolo" : "Dark Souls 3",
        "softwareHouse" : "FromSoftware",
        "genere" : "soulslike",
        "prezzo" : 15.00
    }"""

    response_post = requests.get(url = "http://localhost:8080/api/videogiochi")
    print(response_post.status_code)
    print(json.dumps(response_post.json(), indent= 5))