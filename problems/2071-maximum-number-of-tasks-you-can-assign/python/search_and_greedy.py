class Solution:
    def maxTaskAssign(self, tasks: List[int], workers: List[int], pills: int, strength: int) -> int:
        tasks, workers = sorted(tasks), sorted(workers)

        def can_do(k: int) -> bool:
            """Can the k easiest tasks be done by the k strongest workers?"""
            left = pills
            open_tasks = deque()  # tasks this worker could do with a pill, easiest first
            nxt = 0
            for w in workers[len(workers) - k :]:  # the chosen workers, weakest first
                while nxt < k and tasks[nxt] <= w + strength:
                    open_tasks.append(tasks[nxt])
                    nxt += 1
                if not open_tasks:
                    return False  # even with a pill this worker can do nothing left
                if open_tasks[0] <= w:
                    open_tasks.popleft()  # the easiest open task, without a pill
                elif left:
                    left -= 1
                    open_tasks.pop()  # with a pill, take the hardest task reachable
                else:
                    return False
            return True

        lo, hi = 0, min(len(tasks), len(workers))
        while lo < hi:  # the largest k that can be done
            mid = (lo + hi + 1) // 2
            if can_do(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo
