class Solution:
    def equalFrequency(self, word: str) -> bool:
        count = Counter(word)
        for c in list(count):
            count[c] -= 1  # try removing one copy of this letter
            if len({x for x in count.values() if x > 0}) == 1:  # letters that are gone do not count
                return True
            count[c] += 1
        return False
