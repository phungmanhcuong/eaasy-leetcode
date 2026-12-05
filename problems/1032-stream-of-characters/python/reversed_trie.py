class StreamChecker:
    def __init__(self, words: List[str]):
        self.root = {}
        self.longest = max(map(len, words))
        for word in words:
            node = self.root
            for c in reversed(word):  # insert the word reversed
                node = node.setdefault(c, {})
            node["$"] = True  # a word (read backwards) ends here
        self.stream = deque(maxlen=self.longest)  # only the last `longest` letters can matter

    def query(self, letter: str) -> bool:
        self.stream.append(letter)
        node = self.root
        # walk the stream backwards: a suffix of the stream is a prefix of the reversed stream
        for c in reversed(self.stream):
            node = node.get(c)
            if node is None:
                return False
            if "$" in node:
                return True
        return False
