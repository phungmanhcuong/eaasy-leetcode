class Solution:
    def calculateScore(self, instructions: List[str], values: List[int]) -> int:
        seen = set()
        score = i = 0
        while 0 <= i < len(values) and i not in seen:  # stop outside the array or on a repeat
            seen.add(i)
            if instructions[i] == "add":
                score += values[i]
                i += 1
            else:
                i += values[i]  # jump
        return score
