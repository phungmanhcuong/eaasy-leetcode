class Solution:
    def maxSatisfaction(self, satisfaction: List[int]) -> int:
        total = suffix = 0  # like-time coefficient of the chosen dishes; their sum
        for s in sorted(satisfaction, reverse=True):  # best dishes first
            if suffix + s <= 0:
                break  # adding this dish (and every worse one) would not help
            suffix += s
            total += suffix  # every chosen dish moves one time slot later
        return total
