class Solution:
    def countTexts(self, pressedKeys: str) -> int:
        mod = 1_000_000_007
        n = len(pressedKeys)
        ways = [1] + [0] * n  # ways[i]: messages for the first i presses
        for i in range(1, n + 1):
            key = pressedKeys[i - 1]
            letters = 4 if key in "79" else 3  # how many presses one letter can take
            j = 1
            while j <= letters and j <= i and pressedKeys[i - j] == key:
                ways[i] = (ways[i] + ways[i - j]) % mod  # the last letter used j presses of this key
                j += 1
        return ways[n]
