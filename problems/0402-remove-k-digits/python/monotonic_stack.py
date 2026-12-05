class Solution:
    def removeKdigits(self, num: str, k: int) -> str:
        stack = []  # the digits kept so far, never decreasing while budget lasts
        for c in num:
            while k and stack and stack[-1] > c:
                stack.pop()  # a larger digit in front of a smaller one: remove it
                k -= 1
            stack.append(c)
        if k:
            stack = stack[:-k]  # unused removals: the digits are non-decreasing, cut the tail
        return "".join(stack).lstrip("0") or "0"
