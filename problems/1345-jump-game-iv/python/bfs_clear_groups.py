class Solution:
    def minJumps(self, arr: List[int]) -> int:
        n = len(arr)
        same = defaultdict(list)  # value -> every index with that value
        for i, x in enumerate(arr):
            same[x].append(i)
        seen = {0}
        frontier = [0]
        steps = 0
        while frontier:
            nxt = []
            for i in frontier:
                if i == n - 1:
                    return steps
                for j in same.pop(arr[i], []) + [i - 1, i + 1]:  # pop: never scan this group again
                    if 0 <= j < n and j not in seen:
                        seen.add(j)
                        nxt.append(j)
            frontier = nxt
            steps += 1
        return -1  # not reached
