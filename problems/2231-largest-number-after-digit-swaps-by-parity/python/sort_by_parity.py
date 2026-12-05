class Solution:
    def largestInteger(self, num: int) -> int:
        d = [int(c) for c in str(num)]
        odd = sorted((x for x in d if x % 2), reverse=True)  # the largest digits first
        even = sorted((x for x in d if x % 2 == 0), reverse=True)
        oi = ei = 0
        out = []
        for x in d:  # each place keeps its parity
            if x % 2:
                out.append(odd[oi])
                oi += 1
            else:
                out.append(even[ei])
                ei += 1
        return int("".join(map(str, out)))
