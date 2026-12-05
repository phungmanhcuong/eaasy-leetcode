class Solution:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        change = [0] * 1001  # change[x]: passengers boarding minus passengers leaving at stop x
        for passengers, start, end in trips:
            change[start] += passengers
            change[end] -= passengers  # the seats are free again at the destination
        return all(load <= capacity for load in accumulate(change))
