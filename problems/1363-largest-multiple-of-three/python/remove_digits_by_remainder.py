class Solution:
    def largestMultipleOfThree(self, digits: List[int]) -> str:
        count = [0] * 10
        for d in digits:
            count[d] += 1
        r = sum(digits) % 3

        def remove_smallest(rem: int, times: int) -> bool:
            """Remove `times` digits with value % 3 == rem, smallest first; False if there are not enough."""
            candidates = [d for d in range(rem, 10, 3) for _ in range(count[d])]
            if len(candidates) < times:
                return False
            for d in candidates[:times]:
                count[d] -= 1
            return True

        if r and not remove_smallest(r, 1):  # one digit with remainder r ...
            remove_smallest(3 - r, 2)  # ... or else two digits with remainder 3 - r
        result = "".join(str(d) * count[d] for d in range(9, -1, -1))  # biggest digits first
        return "0" if result.startswith("0") else result  # only zeros left
