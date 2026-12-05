class Solution:
    def rotatedDigits(self, n: int) -> int:
        # state: 0 = invalid, 1 = valid but rotates to itself, 2 = valid and rotates to a different number
        digit_state = [1, 1, 2, 0, 0, 2, 2, 0, 1, 2]
        state = [0] * (n + 1)
        count = 0
        for x in range(n + 1):
            if x < 10:
                state[x] = digit_state[x]
            else:
                head, tail = state[x // 10], digit_state[x % 10]
                state[x] = 0 if head == 0 or tail == 0 else max(head, tail)  # different if any part is
            if state[x] == 2:
                count += 1
        return count
