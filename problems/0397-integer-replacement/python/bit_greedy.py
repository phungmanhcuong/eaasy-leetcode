class Solution:
    def integerReplacement(self, n: int) -> int:
        steps = 0
        while n != 1:
            if n & 1 == 0:
                n >>= 1
            elif n == 3 or n & 3 == 1:
                n -= 1  # ...01 -> ...00: two halvings follow (3 is the exception: 3 -> 2 -> 1)
            else:
                n += 1  # ...11 -> ...00 with a carry: removes a whole run of ones
            steps += 1
        return steps
