class Solution:
    def numOfSubsequences(self, s: str) -> int:
        t_after = s.count("T")
        l = lc = lct = ct = best_c = 0  # ct: 'CT' pairs; best_c: best L-before * T-after
        for c in s:
            best_c = max(best_c, l * t_after)  # insert a 'C' just before this letter
            if c == "L":
                l += 1
            elif c == "C":
                lc += l
                ct += t_after  # T's after this C
            elif c == "T":
                lct += lc
                t_after -= 1
        best_c = max(best_c, l * t_after)  # or at the very end
        return lct + max(ct, lc, best_c)  # 'L' at the start, 'T' at the end, or the best 'C'
