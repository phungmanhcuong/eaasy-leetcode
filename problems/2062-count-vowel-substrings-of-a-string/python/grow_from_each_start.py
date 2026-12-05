class Solution:
    def countVowelSubstrings(self, word: str) -> int:
        count = 0
        for i in range(len(word)):
            seen = set()
            for c in word[i:]:
                if c not in "aeiou":
                    break  # a consonant ends every substring from i
                seen.add(c)
                count += len(seen) == 5
        return count
