class Solution:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        p = sorted(potions)
        # the weakest potion that still works is ceil(success / spell)
        return [len(p) - bisect_left(p, (success + s - 1) // s) for s in spells]
