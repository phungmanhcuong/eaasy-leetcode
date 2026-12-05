class Solution:
    def elevatorRequests(self, n: int, requests: List[int]) -> int:
        floor = time = 0
        for r in requests:
            time += abs(r - floor)  # one second per floor
            floor = r
        return time
