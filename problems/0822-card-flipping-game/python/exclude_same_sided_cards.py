class Solution:
    def flipgame(self, fronts: List[int], backs: List[int]) -> int:
        # a number printed on both sides of one card faces up whichever way the card lies
        blocked = {f for f, b in zip(fronts, backs) if f == b}
        return min((x for x in fronts + backs if x not in blocked), default=0)
