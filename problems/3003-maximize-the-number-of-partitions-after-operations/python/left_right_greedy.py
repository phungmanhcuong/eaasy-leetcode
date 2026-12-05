class Solution:
    def maxPartitionsAfterOperations(self, s: str, k: int) -> int:
        n = len(s)

        def greedy(order):
            """parts[i], mask[i]: finished pieces and open-piece letters before position i in this order."""
            parts, masks = [0], [0]
            for i in order:
                bit = 1 << (ord(s[i]) - 97)
                mask = masks[-1] | bit
                if bin(mask).count("1") > k:
                    parts.append(parts[-1] + 1)  # s[i] starts a new piece
                    masks.append(bit)
                else:
                    parts.append(parts[-1])
                    masks.append(mask)
            return parts, masks

        left_parts, left_mask = greedy(range(n))  # index i: s[0..i-1]
        rp, rmask = greedy(range(n - 1, -1, -1))  # index t: the last t letters
        best = left_parts[n] + 1  # no change at all
        for i in range(n):  # change s[i]
            lm, r = left_mask[i], rmask[n - 1 - i]  # open pieces just left and just right of i
            base = left_parts[i] + rp[n - 1 - i]
            union = bin(lm | r).count("1")
            if bin(lm).count("1") == k and bin(r).count("1") == k and union < 26:
                got = base + 3  # a fresh letter fits in neither open piece: it stands alone
            elif union + 1 <= k:
                got = base + 1  # everything around i must stay in one piece
            else:
                got = base + 2  # a letter can be chosen that forces one cut
            best = max(best, got)
        return best
