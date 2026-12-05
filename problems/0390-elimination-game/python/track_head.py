class Solution:
    def lastRemaining(self, n: int) -> int:
        head = 1  # the first number still in the list
        step = 1  # distance between neighbouring remaining numbers
        remaining = n
        from_left = True
        while remaining > 1:
            # the head is removed when sweeping from the left, or from the right with an odd count
            if from_left or remaining % 2 == 1:
                head += step
            remaining //= 2
            step *= 2
            from_left = not from_left
        return head
