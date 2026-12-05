class Solution:
    def earliestFullBloom(self, plantTime: List[int], growTime: List[int]) -> int:
        planted = bloom = 0  # planted: the day planting of the current seed is finished
        for p, g in sorted(zip(plantTime, growTime), key=lambda x: -x[1]):  # slowest growers first
            planted += p
            bloom = max(bloom, planted + g)
        return bloom
