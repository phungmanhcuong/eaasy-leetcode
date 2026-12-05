class Solution:
    def lastInteger(self, n: int) -> int:
        head, step, count, from_left = 1, 1, n, True  # first number left, gap, how many left
        while count > 1:
            if not from_left and count % 2 == 0:
                head += step  # from the right with an even count, the first number is deleted
            step *= 2
            count = (count + 1) // 2  # every second number goes
            from_left = not from_left
        return head
