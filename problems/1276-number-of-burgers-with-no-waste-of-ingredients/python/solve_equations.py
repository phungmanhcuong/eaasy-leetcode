class Solution:
    def numOfBurgers(self, tomatoSlices: int, cheeseSlices: int) -> List[int]:
        # jumbo: 4 tomato + 1 cheese; small: 2 tomato + 1 cheese
        twice_jumbo = tomatoSlices - 2 * cheeseSlices  # from 4J + 2S = T and J + S = C
        if twice_jumbo < 0 or twice_jumbo % 2:
            return []
        jumbo = twice_jumbo // 2
        small = cheeseSlices - jumbo
        return [jumbo, small] if small >= 0 else []
