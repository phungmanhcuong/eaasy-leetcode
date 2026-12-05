class Solution:
    def getWinner(self, arr: List[int], k: int) -> int:
        champion, wins = arr[0], 0
        for x in arr[1:]:
            if x > champion:
                champion, wins = x, 1  # a new champion, with one win so far
            else:
                wins += 1
            if wins == k:
                return champion
        return champion  # the maximum: it would win every later round anyway
