class Solution:
    def numWays(self, words: List[str], target: str) -> int:
        mod = 1_000_000_007
        t = len(target)
        ways = [1] + [0] * t  # ways[i]: ways to build target[:i] from the columns seen so far
        for k in range(len(words[0])):
            count = Counter(w[k] for w in words)  # how many words have each letter in column k
            for i in range(min(t, k + 1), 0, -1):  # backwards: column k supplies at most one letter
                ways[i] = (ways[i] + ways[i - 1] * count[target[i - 1]]) % mod
        return ways[t]
