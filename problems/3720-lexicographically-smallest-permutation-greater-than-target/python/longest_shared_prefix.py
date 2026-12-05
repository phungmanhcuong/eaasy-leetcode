class Solution:
    def lexGreaterPermutation(self, s: str, target: str) -> str:
        n = len(s)
        left = [Counter(s)]  # left[i]: letters still unused after copying target[0..i-1]
        for ch in target:
            nxt = left[-1].copy()
            nxt[ch] -= 1
            if nxt[ch] < 0:
                break
            left.append(nxt)
        for i in range(min(len(left) - 1, n - 1), -1, -1):  # copy target[0..i-1], then go bigger at i
            cnt = left[i]
            bigger = [c for c in cnt if cnt[c] > 0 and c > target[i]]
            if bigger:
                c = min(bigger)  # the smallest letter bigger than target[i]
                rest = cnt.copy()
                rest[c] -= 1
                return target[:i] + c + "".join(sorted(rest.elements()))  # the rest as small as possible
        return ""
