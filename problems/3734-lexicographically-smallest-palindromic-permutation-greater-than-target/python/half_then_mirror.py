class Solution:
    def lexPalindromicPermutation(self, s: str, target: str) -> str:
        cnt = Counter(s)
        odd = [c for c in cnt if cnt[c] % 2]
        if len(odd) > 1:
            return ""  # no palindrome at all
        middle = odd[0] if odd else ""
        half = Counter({c: v // 2 for c, v in cnt.items()})
        h = len(s) // 2
        build = lambda x: x + middle + x[::-1]
        left = [half]  # letters unused after copying target[0..i-1] into the half
        for ch in target[:h]:
            nxt = left[-1].copy()
            nxt[ch] -= 1
            if nxt[ch] < 0:
                break
            left.append(nxt)
        if len(left) == h + 1 and build(target[:h]) > target:  # the half equal to target's first half
            return build(target[:h])
        for i in range(min(len(left) - 1, h - 1), -1, -1):
            bigger = [c for c in left[i] if left[i][c] > 0 and c > target[i]]
            if bigger:
                c = min(bigger)  # bigger at spot i, smallest rest
                rest = left[i].copy()
                rest[c] -= 1
                return build(target[:i] + c + "".join(sorted(rest.elements())))
        return ""
