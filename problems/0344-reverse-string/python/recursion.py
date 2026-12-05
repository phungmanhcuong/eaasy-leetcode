class Solution:
    def reverseString(self, s: List[str]) -> None:
        def reverse(lo: int, hi: int) -> None:
            if lo >= hi:
                return  # zero or one character left: nothing to do
            s[lo], s[hi] = s[hi], s[lo]
            reverse(lo + 1, hi - 1)

        reverse(0, len(s) - 1)
