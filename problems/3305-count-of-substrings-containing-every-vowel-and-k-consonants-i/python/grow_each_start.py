class Solution:
    def countOfSubstrings(self, word: str, k: int) -> int:
        count = 0
        for i in range(len(word)):
            vowels, consonants = set(), 0
            for c in word[i:]:
                if c in "aeiou":
                    vowels.add(c)
                else:
                    consonants += 1
                    if consonants > k:
                        break  # longer substrings only have more consonants
                if len(vowels) == 5 and consonants == k:
                    count += 1
        return count
