class Solution:
    def maxScoreWords(self, words: List[str], letters: List[str], score: List[int]) -> int:
        left = Counter(letters)  # letters still available
        needs = [Counter(w) for w in words]
        gains = [sum(score[ord(c) - 97] for c in w) for w in words]

        def best(i: int) -> int:
            """Best score obtainable from words[i:] with the letters still available."""
            if i == len(words):
                return 0
            result = best(i + 1)  # skip word i
            if all(left[c] >= k for c, k in needs[i].items()):  # take word i if the letters allow
                left.subtract(needs[i])
                result = max(result, gains[i] + best(i + 1))
                left.update(needs[i])  # give the letters back
            return result

        return best(0)
