class Solution:
    def findCrossingTime(self, n: int, k: int, time: List[List[int]]) -> int:
        def slow_key(i: int) -> tuple:
            return (-(time[i][0] + time[i][2]), -i)  # least efficient first

        wait_left = [slow_key(i) for i in range(k)]
        heapq.heapify(wait_left)
        wait_right, work_left, work_right = [], [], []  # work heaps: (free at, worker)
        now, boxes_left = 0, n  # boxes still to be picked up on the right side
        while boxes_left or work_right or wait_right:
            while work_left and work_left[0][0] <= now:
                heapq.heappush(wait_left, slow_key(heapq.heappop(work_left)[1]))
            while work_right and work_right[0][0] <= now:
                heapq.heappush(wait_right, slow_key(heapq.heappop(work_right)[1]))
            if wait_right:  # someone carrying a box always crosses first
                w = -heapq.heappop(wait_right)[1]
                now += time[w][2]
                heapq.heappush(work_left, (now + time[w][3], w))
            elif boxes_left and wait_left:
                w = -heapq.heappop(wait_left)[1]
                now += time[w][0]
                boxes_left -= 1
                heapq.heappush(work_right, (now + time[w][1], w))
            else:  # nobody can move: jump to the next worker who becomes free
                nxt = work_right[0][0] if work_right else inf
                if boxes_left and work_left:
                    nxt = min(nxt, work_left[0][0])
                now = nxt
        return now  # the last worker has just reached the left side
