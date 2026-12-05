class Solution:
    def customSortString(self, order: str, s: str) -> str:
        count = Counter(s)
        parts = [c * count.pop(c, 0) for c in order]  # the ordered letters first, in the given order
        parts.extend(c * k for c, k in count.items())  # the rest may go anywhere: put them at the end
        return "".join(parts)
