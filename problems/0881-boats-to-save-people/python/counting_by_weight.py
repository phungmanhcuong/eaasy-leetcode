class Solution:
    def numRescueBoats(self, people: List[int], limit: int) -> int:
        count = [0] * (limit + 1)
        for p in people:
            count[p] += 1
        light, heavy = 1, limit
        boats, left = 0, len(people)
        while left:
            while count[heavy] == 0:
                heavy -= 1  # the heaviest weight still present
            count[heavy] -= 1
            left -= 1
            boats += 1
            while light <= limit and count[light] == 0:
                light += 1  # the lightest weight still present
            if left and light + heavy <= limit:
                count[light] -= 1  # a partner for the heaviest
                left -= 1
        return boats
