class Solution:
    def canReach(self, arr: List[int], start: int) -> bool:
        seen = {start}
        queue = deque([start])
        while queue:
            i = queue.popleft()
            if arr[i] == 0:
                return True
            for j in (i + arr[i], i - arr[i]):
                if 0 <= j < len(arr) and j not in seen:
                    seen.add(j)
                    queue.append(j)
        return False  # every reachable index has been tried
