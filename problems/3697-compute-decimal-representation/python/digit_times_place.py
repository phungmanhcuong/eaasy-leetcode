class Solution:
    def decimalRepresentation(self, n: int) -> List[int]:
        s = str(n)
        return [int(d) * 10 ** (len(s) - 1 - i) for i, d in enumerate(s) if d != "0"]  # skip zero digits
