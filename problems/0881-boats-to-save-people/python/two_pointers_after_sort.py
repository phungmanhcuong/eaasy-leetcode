class Solution:
    def numRescueBoats(self, people: List[int], limit: int) -> int:
        w = sorted(people)
        light, heavy = 0, len(w) - 1
        boats = 0
        while light <= heavy:
            if w[light] + w[heavy] <= limit:
                light += 1  # the lightest person rides with the heaviest
            heavy -= 1  # the heaviest person leaves in this boat either way
            boats += 1
        return boats
