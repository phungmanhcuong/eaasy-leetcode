class Solution:
    def eatenApples(self, apples: List[int], days: List[int]) -> int:
        heap = []  # [rot day, apples left]
        eaten = day = 0
        while day < len(apples) or heap:
            if day < len(apples) and apples[day]:
                heapq.heappush(heap, [day + days[day], apples[day]])
            while heap and (heap[0][0] <= day or heap[0][1] == 0):
                heapq.heappop(heap)  # rotten or used up
            if heap:
                heap[0][1] -= 1  # eat one from the batch that rots soonest
                eaten += 1
            day += 1
        return eaten
