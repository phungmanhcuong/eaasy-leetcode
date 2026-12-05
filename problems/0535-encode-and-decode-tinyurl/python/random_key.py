class Codec:
    ALPHABET = string.digits + string.ascii_lowercase + string.ascii_uppercase  # 62 characters
    PREFIX = "http://tinyurl.com/"

    def __init__(self):
        self.long_of = {}
        self.key_of = {}

    def encode(self, longUrl: str) -> str:
        while longUrl not in self.key_of:
            key = "".join(random.choice(self.ALPHABET) for _ in range(6))
            if key not in self.long_of:  # 62^6 keys: a collision is rare, but must be handled
                self.long_of[key] = longUrl
                self.key_of[longUrl] = key
        return self.PREFIX + self.key_of[longUrl]

    def decode(self, shortUrl: str) -> str:
        return self.long_of[shortUrl[len(self.PREFIX):]]
