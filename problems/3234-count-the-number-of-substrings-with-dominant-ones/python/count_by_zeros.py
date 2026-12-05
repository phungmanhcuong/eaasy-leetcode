class Solution:
    def numberOfSubstrings(self, s: str) -> int:
        zeros = []  # positions of the zeros seen so far
        total = 0
        for r, c in enumerate(s):
            if c == "0":
                zeros.append(r)
            k = len(zeros)
            total += r - (zeros[-1] if zeros else -1)  # z = 0: every start after the last zero works
            z = 1
            while z <= k and z * z + z <= r + 1:
                hi = zeros[k - z]  # starts in (lo, hi] give exactly z zeros
                lo = zeros[k - z - 1] if k - z - 1 >= 0 else -1
                limit = r + 1 - z - z * z  # ones = (r - start + 1) - z must be at least z^2
                total += max(0, min(hi, limit) - lo)
                z += 1
        return total
