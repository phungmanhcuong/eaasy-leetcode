class Solution:
    def numTeams(self, rating: List[int]) -> int:
        teams = 0
        for j, mid in enumerate(rating):  # j is the middle soldier
            left_smaller = sum(x < mid for x in rating[:j])
            left_larger = j - left_smaller
            right_smaller = sum(x < mid for x in rating[j + 1 :])
            right_larger = len(rating) - j - 1 - right_smaller
            teams += left_smaller * right_larger + left_larger * right_smaller  # up-up and down-down
        return teams
