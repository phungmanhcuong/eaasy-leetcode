class Solution:
    def minimumDistance(self, word: str) -> int:
        def dist(a: int, b: int) -> int:
            return abs(a // 6 - b // 6) + abs(a % 6 - b % 6)  # the keyboard has 6 columns

        # best[f]: least total distance so far when one finger is on the last typed letter
        # and the other finger is on key f (26 = not placed yet, which is free)
        best = {26: 0}
        for prev_ch, cur_ch in zip(word, word[1:]):
            prev, cur = ord(prev_ch) - 65, ord(cur_ch) - 65
            nxt = {}
            for f, d in best.items():
                # the finger on prev types cur; the other finger stays on f
                nxt[f] = min(nxt.get(f, inf), d + dist(prev, cur))
                # the other finger types cur; the finger on prev becomes the "other" one
                nxt[prev] = min(nxt.get(prev, inf), d + (0 if f == 26 else dist(f, cur)))
            best = nxt
        return min(best.values())
