class Master:
    """LeetCode's hidden interface: tells how many positions of a guess match the secret word."""

    def __init__(self, secret, words):
        self._secret = secret
        self._words = set(words)
        self.calls = 0
        self.calls_when_found = -1

    def guess(self, word: str) -> int:
        self.calls += 1
        if word not in self._words:
            return -1
        matches = sum(a == b for a, b in zip(self._secret, word))
        if matches == len(self._secret) and self.calls_when_found < 0:
            self.calls_when_found = self.calls
        return matches
