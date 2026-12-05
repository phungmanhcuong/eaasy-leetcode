class Solution:
    def miceAndCheese(self, reward1: List[int], reward2: List[int], k: int) -> int:
        gains = sorted((a - b for a, b in zip(reward1, reward2)), reverse=True)  # switch to the first mouse
        return sum(reward2) + sum(gains[:k])  # the k biggest gains (exactly k are required)
