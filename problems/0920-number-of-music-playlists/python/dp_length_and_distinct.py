class Solution:
    def numMusicPlaylists(self, n: int, goal: int, k: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * n  # ways[j]: playlists of the current length that use exactly j different songs
        for length in range(1, goal + 1):
            nxt = [0] * (n + 1)
            for j in range(1, min(length, n) + 1):
                # the last song is new: any of the n - (j - 1) songs not used before
                nxt[j] = ways[j - 1] * (n - j + 1)
                # the last song is a replay: one of the j used songs, except the k most recent ones
                if j > k:
                    nxt[j] += ways[j] * (j - k)
                nxt[j] %= mod
            ways = nxt
        return ways[n]
