class Solution:
    def findingUsersActiveMinutes(self, logs: List[List[int]], k: int) -> List[int]:
        minutes = defaultdict(set)  # user -> distinct minutes they were active
        for user, minute in logs:
            minutes[user].add(minute)
        res = [0] * k
        for m in minutes.values():
            res[len(m) - 1] += 1  # res[j] counts users with j + 1 active minutes
        return res
