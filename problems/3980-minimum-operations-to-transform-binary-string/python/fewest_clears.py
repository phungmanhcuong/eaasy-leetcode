class Solution:
    def minOperations(self, s1: str, s2: str) -> int:
        n = len(s1)
        ones_diff = s2.count("1") - s1.count("1")
        clears, covered_up_to = 0, -1  # spots up to covered_up_to are touched by a chosen clear
        for p in range(n):
            if s1[p] == "1" and s2[p] == "0" and p > covered_up_to:
                if n == 1:
                    return -1  # no neighbour to clear with
                clears += 1
                covered_up_to = p + 1 if p + 1 < n else p  # clear (p, p + 1), or (p - 1, p) at the end
        return ones_diff + 3 * clears
