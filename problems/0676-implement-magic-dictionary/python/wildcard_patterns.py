class MagicDictionary:
    def __init__(self):
        self.words = set()
        self.patterns = defaultdict(int)  # "h*llo" -> number of words matching it

    def buildDict(self, dictionary: List[str]) -> None:
        for word in dictionary:
            self.words.add(word)
            for i in range(len(word)):
                self.patterns[word[:i] + "*" + word[i + 1:]] += 1

    def search(self, searchWord: str) -> bool:
        known = searchWord in self.words
        for i in range(len(searchWord)):
            matches = self.patterns.get(searchWord[:i] + "*" + searchWord[i + 1:], 0)
            # a match that is the word itself does not count: some other word must share the pattern
            if matches > 1 or (matches == 1 and not known):
                return True
        return False
