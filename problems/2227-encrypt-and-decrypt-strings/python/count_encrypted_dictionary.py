class Encrypter:
    def __init__(self, keys: List[str], values: List[str], dictionary: List[str]):
        self.code = dict(zip(keys, values))
        self.encrypted_words = Counter(e for e in map(self.encrypt, dictionary) if e)  # encryption -> count

    def encrypt(self, word1: str) -> str:
        if any(c not in self.code for c in word1):
            return ""  # a letter with no code cannot be encrypted
        return "".join(self.code[c] for c in word1)

    def decrypt(self, word2: str) -> int:
        return self.encrypted_words[word2]  # only dictionary words count
