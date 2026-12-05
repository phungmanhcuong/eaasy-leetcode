class Solution:
    def findWords(self, words: List[str]) -> List[str]:
        rows = [set("qwertyuiop"), set("asdfghjkl"), set("zxcvbnm")]
        # every letter of the word belongs to one row
        return [w for w in words if any(set(w.lower()) <= row for row in rows)]
