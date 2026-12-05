class Solution:
    def superpalindromesInRange(self, left: str, right: str) -> int:
        lo, hi = int(left), int(right)
        count = 0
        # the root has at most 9 digits: build it from a left half of at most 5 digits
        for half in range(1, 100_000):
            h = str(half)
            # odd length (the last digit of the half is the middle) and even length
            for root_text in (h + h[-2::-1], h + h[::-1]):
                square = int(root_text) ** 2
                if lo <= square <= hi:
                    text = str(square)
                    if text == text[::-1]:
                        count += 1
        return count
