class Solution:
    def unhappyFriends(self, n: int, preferences: List[List[int]], pairs: List[List[int]]) -> int:
        rank = [[0] * n for _ in range(n)]  # rank[x][y]: position of y in x's list (smaller = liked more)
        for x, prefs in enumerate(preferences):
            for i, y in enumerate(prefs):
                rank[x][y] = i
        partner = [0] * n
        for a, b in pairs:
            partner[a], partner[b] = b, a
        unhappy = 0
        for x in range(n):
            liked_more = preferences[x][: rank[x][partner[x]]]  # everyone x likes more than its partner
            if any(rank[u][x] < rank[u][partner[u]] for u in liked_more):
                unhappy += 1  # some u also likes x more than u's own partner
        return unhappy
