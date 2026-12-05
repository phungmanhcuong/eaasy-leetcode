class Solution:
    def customSortString(self, order: str, s: str) -> str:
        rank = {c: i for i, c in enumerate(order)}
        # letters not mentioned sort after all the others
        return "".join(sorted(s, key=lambda c: rank.get(c, len(order))))
