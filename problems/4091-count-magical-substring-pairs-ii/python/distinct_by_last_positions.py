class Solution:
    def countMagicalPairs(self, s: str) -> int:
        n = len(s)

        def count_by_gaps(positions, none, going_left):
            """From each letter's nearest position (none = `none`), count substrings by their number of different letters."""
            p = sorted((x for x in positions if x != none), reverse=going_left)  # nearest first
            count = [0] * 27
            for d in range(1, len(p) + 1):
                beyond = p[d] if d < len(p) else none  # the next letter to join
                count[d] = abs(p[d - 1] - beyond)  # the far end can be anywhere in between
            return count

        left = [None] * n  # left[j][d] = substrings ending at j with d different letters
        last = [-1] * 26
        for j, c in enumerate(s):
            last[ord(c) - 97] = j
            left[j] = count_by_gaps(last, -1, True)
        nxt = [n] * 26
        total = 0
        for j in range(n - 1, 0, -1):  # the right piece starts at j
            nxt[ord(s[j]) - 97] = j
            right = count_by_gaps(nxt, n, False)
            lj = left[j - 1]
            total += sum(lj[d] * right[d] for d in range(1, 27))
        return total
