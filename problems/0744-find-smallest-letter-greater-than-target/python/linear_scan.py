class Solution:
    def nextGreatestLetter(self, letters: List[str], target: str) -> str:
        for c in letters:
            if c > target:
                return c  # sorted: the first greater letter is the smallest greater letter
        return letters[0]
