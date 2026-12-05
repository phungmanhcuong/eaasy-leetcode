class Solution:
    def maximumGain(self, s: str, x: int, y: int) -> int:
        def remove(text: str, pair: str, points: int):
            """Removes every `pair` with a stack; returns (points earned, what is left)."""
            stack, earned = [], 0
            for c in text:
                if c == pair[1] and stack and stack[-1] == pair[0]:
                    stack.pop()
                    earned += points
                else:
                    stack.append(c)
            return earned, "".join(stack)

        first, second = (("ab", x), ("ba", y)) if x >= y else (("ba", y), ("ab", x))  # the better pair first
        gained1, rest = remove(s, *first)
        gained2, _ = remove(rest, *second)
        return gained1 + gained2
