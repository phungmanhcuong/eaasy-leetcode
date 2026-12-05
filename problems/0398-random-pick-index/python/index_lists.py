class Solution:
    def __init__(self, nums: List[int]):
        self.indices = defaultdict(list)  # value -> every index where it occurs
        for i, x in enumerate(nums):
            self.indices[x].append(i)

    def pick(self, target: int) -> int:
        places = self.indices[target]
        return places[random.randrange(len(places))]
