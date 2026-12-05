class Solution:
    def numsSameConsecDiff(self, n: int, k: int) -> List[int]:
        current = list(range(1, 10))  # no leading zero
        for _ in range(n - 1):
            nxt = []
            for x in current:
                last = x % 10
                for digit in {last + k, last - k}:  # a set: for k = 0 both choices are the same digit
                    if 0 <= digit <= 9:
                        nxt.append(x * 10 + digit)
            current = nxt
        return current
