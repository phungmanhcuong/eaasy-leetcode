class Solution:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        n = len(s)
        letter_left = s.count(letter)  # copies of `letter` from the current position on
        stack = []
        letter_in = 0  # copies of `letter` in the stack
        for i, c in enumerate(s):
            while stack and stack[-1] > c and len(stack) - 1 + (n - i) >= k:  # still enough to reach length k
                if stack[-1] == letter and letter_in - 1 + letter_left < repetition:
                    break  # dropping it would leave too few copies of `letter`
                if stack.pop() == letter:
                    letter_in -= 1
            if len(stack) < k:
                if c == letter:
                    stack.append(c)
                    letter_in += 1
                elif k - len(stack) > repetition - letter_in:  # keep room for the needed copies
                    stack.append(c)
            if c == letter:
                letter_left -= 1
        return "".join(stack)
