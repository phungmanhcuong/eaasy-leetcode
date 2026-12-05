class Solution:
    def numMusicPlaylists(self, n: int, goal: int, k: int) -> int:
        mod = 1_000_000_007

        @cache
        def count(length: int, distinct: int) -> int:
            """Playlists of the given length that use exactly `distinct` different songs."""
            if length == 0:
                return 1 if distinct == 0 else 0
            if distinct == 0 or distinct > length:
                return 0
            res = count(length - 1, distinct - 1) * (n - distinct + 1)  # the last song is new
            if distinct > k:
                res += count(length - 1, distinct) * (distinct - k)  # the last song is a replay
            return res % mod

        return count(goal, n)
