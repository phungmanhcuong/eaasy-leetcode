class Solution:
    def punishmentNumber(self, n: int) -> int:
        def can_split(s: str, left: int) -> bool:
            """Can s be cut into pieces that add up to `left`?"""
            if not s:
                return left == 0
            for end in range(1, len(s) + 1):
                value = int(s[:end])
                if value > left:
                    break  # pieces only grow: stop early
                if can_split(s[end:], left - value):
                    return True
            return False

        return sum(i * i for i in range(1, n + 1) if can_split(str(i * i), i))
