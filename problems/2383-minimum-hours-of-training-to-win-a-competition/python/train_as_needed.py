class Solution:
    def minNumberOfHours(self, initialEnergy: int, initialExperience: int, energy: List[int], experience: List[int]) -> int:
        hours = max(0, sum(energy) + 1 - initialEnergy)  # energy only goes down, so need the total + 1
        exp = initialExperience
        for x in experience:
            if exp <= x:
                hours += x + 1 - exp  # train just enough to be strictly above this opponent
                exp = x + 1
            exp += x  # winning adds their experience
        return hours
