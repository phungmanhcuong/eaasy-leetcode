class Solution:
    def longestValidParentheses(self, s: str) -> int:
        def scan(text: Iterable[str], opener: str) -> int:
            open_count = close_count = best = 0
            for c in text:
                if c == opener:
                    open_count += 1
                else:
                    close_count += 1
                if open_count == close_count:
                    best = max(best, 2 * close_count)  # balanced since the last reset
                elif close_count > open_count:
                    open_count = close_count = 0  # a closer too many: nothing valid can cross this point
            return best

        # left to right "(" opens; right to left ")" opens
        return max(scan(s, "("), scan(reversed(s), ")"))  # reversed() walks backwards without copying
