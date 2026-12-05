class Codec:
    ALPHABET = string.digits + string.ascii_lowercase + string.ascii_uppercase  # 62 characters
    PREFIX = "http://tinyurl.com/"

    def __init__(self):
        self.long_of = {}  # key -> long URL
        self.key_of = {}  # long URL -> key (the same URL keeps its key)

    def encode(self, longUrl: str) -> str:
        if longUrl not in self.key_of:
            key = self._to_base62(len(self.key_of))  # the next free number
            self.key_of[longUrl] = key
            self.long_of[key] = longUrl
        return self.PREFIX + self.key_of[longUrl]

    def decode(self, shortUrl: str) -> str:
        return self.long_of[shortUrl[len(self.PREFIX):]]

    def _to_base62(self, n: int) -> str:
        digits = []
        while True:
            n, r = divmod(n, 62)
            digits.append(self.ALPHABET[r])
            if n == 0:
                return "".join(reversed(digits))
