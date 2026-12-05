class Solution:
    def lexicalOrder(self, n: int) -> List[int]:
        res = []
        cur = 1
        for _ in range(n):
            res.append(cur)
            if cur * 10 <= n:
                cur *= 10  # go one level deeper: append a 0
            else:
                # no child: climb while the current number has no next sibling
                while cur % 10 == 9 or cur == n:
                    cur //= 10
                cur += 1  # the next sibling
        return res
