class Solution:
    def removeStones(self, stones: List[List[int]]) -> int:
        by_row, by_col = defaultdict(list), defaultdict(list)
        for i, (r, c) in enumerate(stones):
            by_row[r].append(i)
            by_col[c].append(i)
        seen = set()
        components = 0
        for start in range(len(stones)):
            if start in seen:
                continue
            components += 1
            seen.add(start)
            stack = [start]
            while stack:
                r, c = stones[stack.pop()]
                # pop() empties the list: each row and each column is expanded only once
                for group in (by_row[r], by_col[c]):
                    while group:
                        j = group.pop()
                        if j not in seen:
                            seen.add(j)
                            stack.append(j)
        return len(stones) - components
