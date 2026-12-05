class Solution:
    def countOfSubstrings(self, word: str, k: int) -> int:
        def at_least(c: int) -> int:
            """Substrings with every vowel and at least c consonants."""
            vowel_count = Counter()
            consonants = left = total = 0
            for ch in word:
                if ch in "aeiou":
                    vowel_count[ch] += 1
                else:
                    consonants += 1
                while len(vowel_count) == 5 and consonants >= c:  # still good without word[left]?
                    d = word[left]
                    if d in "aeiou":
                        vowel_count[d] -= 1
                        if vowel_count[d] == 0:
                            del vowel_count[d]
                    else:
                        consonants -= 1
                    left += 1
                total += left  # starts 0..left-1 all work for this end
            return total

        return at_least(k) - at_least(k + 1)  # exactly k = at least k minus at least k + 1
