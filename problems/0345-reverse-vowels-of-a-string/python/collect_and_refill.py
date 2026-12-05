class Solution:
    def reverseVowels(self, s: str) -> str:
        vowels = set("aeiouAEIOU")
        found = [c for c in s if c in vowels]
        # every vowel position receives the last vowel not yet handed out
        return "".join(found.pop() if c in vowels else c for c in s)
