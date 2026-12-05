class Solution:
    def maxVowels(self, s: str, k: int) -> int:
        is_vowel = [c in "aeiou" for c in s]
        count = best = sum(is_vowel[:k])
        for i in range(k, len(s)):
            count += is_vowel[i] - is_vowel[i - k]  # one letter enters, one leaves
            best = max(best, count)
        return best
