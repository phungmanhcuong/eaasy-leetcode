class Solution:
    def minValidStrings(self, words: List[str], target: str) -> int:
        def z_function(s: str) -> List[int]:
            z = [0] * len(s)
            l = r = 0
            for i in range(1, len(s)):
                if i < r:
                    z[i] = min(r - i, z[i - l])
                while i + z[i] < len(s) and s[z[i]] == s[i + z[i]]:
                    z[i] += 1
                if i + z[i] > r:
                    l, r = i, i + z[i]
            return z

        n = len(target)
        reach = [0] * n  # longest word prefix that starts at each position
        for w in words:
            z = z_function(w + "#" + target)  # '#' stops matches from running past the word
            for i in range(n):
                reach[i] = max(reach[i], z[len(w) + 1 + i])
        jumps = end = far = 0  # end: covered with `jumps` pieces; far: one more piece could cover
        for i in range(n):
            far = max(far, i + reach[i])
            if i == end:  # we must start a new piece here
                if far <= i:
                    return -1  # stuck: nothing starts here
                jumps += 1
                end = far
        return jumps
