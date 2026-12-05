class Solution:
    def maxLength(self, arr: List[str]) -> int:
        masks = []
        for w in arr:
            mask = 0
            for c in w:
                mask |= 1 << (ord(c) - 97)
            if bin(mask).count("1") == len(w):  # a word with a repeated letter can never be used
                masks.append(mask)
        reachable = {0}  # every letter set that can be built from the words seen so far
        for m in masks:
            reachable |= {r | m for r in reachable if not r & m}
        return max(bin(r).count("1") for r in reachable)
