class Solution:
    def removeInvalidParentheses(self, s: str) -> List[str]:
        def is_valid(t: str) -> bool:
            depth = 0
            for c in t:
                if c == "(":
                    depth += 1
                elif c == ")":
                    depth -= 1
                    if depth < 0:
                        return False
            return depth == 0

        level = {s}
        while True:
            valid = [t for t in level if is_valid(t)]
            if valid:
                return valid  # the first level with valid strings uses the fewest removals
            # every string with one more bracket removed
            level = {t[:i] + t[i + 1:] for t in level for i, c in enumerate(t) if c in "()"}
