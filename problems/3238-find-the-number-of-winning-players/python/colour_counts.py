class Solution:
    def winningPlayerCount(self, n: int, pick: List[List[int]]) -> int:
        count = Counter(map(tuple, pick))  # (player, colour) -> balls
        # player i needs more than i balls of one colour
        return sum(1 for i in range(n) if any(count[(i, c)] > i for c in range(11)))
