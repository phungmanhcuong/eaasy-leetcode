class Solution:
    LETTERS = {"2": "abc", "3": "def", "4": "ghi", "5": "jkl", "6": "mno", "7": "pqrs", "8": "tuv", "9": "wxyz"}

    def letterCombinations(self, digits: str) -> List[str]:
        if not digits:
            return []
        level = [""]  # one way to write nothing
        for d in digits:
            level = [prefix + c for prefix in level for c in self.LETTERS[d]]
        return level
