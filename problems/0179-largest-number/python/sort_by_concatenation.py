class Solution:
    def largestNumber(self, nums: List[int]) -> str:
        parts = [str(x) for x in nums]

        def order(a: str, b: str) -> int:
            """Negative when a must come before b: putting a first gives the larger text."""
            if a + b > b + a:
                return -1
            if a + b < b + a:
                return 1
            return 0

        parts.sort(key=cmp_to_key(order))
        if parts[0] == "0":
            return "0"  # the largest piece is 0, so all are: "000" must be written "0"
        return "".join(parts)
