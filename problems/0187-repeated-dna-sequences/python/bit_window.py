class Solution:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        code = {"A": 0, "C": 1, "G": 2, "T": 3}  # two bits per letter
        mask = (1 << 20) - 1  # 10 letters = 20 bits
        seen = set()
        reported = set()
        res = []
        window = 0
        for i, c in enumerate(s):
            window = ((window << 2) | code[c]) & mask  # push the new letter in, drop the oldest
            if i >= 9:
                if window in seen:
                    if window not in reported:
                        reported.add(window)
                        res.append(s[i - 9:i + 1])
                else:
                    seen.add(window)
        return res
