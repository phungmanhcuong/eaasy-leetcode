class Solution:
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        return sum(stones.count(j) for j in jewels)  # jewel types are distinct: nothing is counted twice
