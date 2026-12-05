class Solution:
    def findKthNumber(self, n: int, k: int) -> int:
        def count_under(prefix: int) -> int:
            """How many numbers in 1..n start with the digits of prefix."""
            count = 0
            first, nxt = prefix, prefix + 1  # on each level the numbers with this prefix form [first, nxt)
            while first <= n:
                count += min(n + 1, nxt) - first  # the level may be cut off by n
                first *= 10
                nxt *= 10
            return count

        cur = 1  # the current number: the first in dictionary order
        k -= 1  # steps still to make
        while k > 0:
            size = count_under(cur)  # numbers in the subtree of cur (cur itself included)
            if size <= k:
                k -= size  # the answer is not below cur: skip the whole subtree
                cur += 1  # next sibling
            else:
                k -= 1  # the answer is below cur: step onto its first child
                cur *= 10
        return cur
