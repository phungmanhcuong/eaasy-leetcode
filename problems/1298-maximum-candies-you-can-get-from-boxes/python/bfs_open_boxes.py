class Solution:
    def maxCandies(
        self,
        status: List[int],
        candies: List[int],
        keys: List[List[int]],
        containedBoxes: List[List[int]],
        initialBoxes: List[int],
    ) -> int:
        can_open = [s == 1 for s in status]  # open, or we have its key
        held = set(initialBoxes)  # boxes we have, opened or not
        used = set()  # boxes already opened and emptied
        ready = deque(b for b in initialBoxes if can_open[b])
        used.update(ready)
        total = 0
        while ready:
            b = ready.popleft()
            total += candies[b]
            for k in keys[b]:
                can_open[k] = True
                if k in held and k not in used:  # a box we were holding can now be opened
                    used.add(k)
                    ready.append(k)
            for inner in containedBoxes[b]:
                held.add(inner)
                if can_open[inner] and inner not in used:
                    used.add(inner)
                    ready.append(inner)
        return total
