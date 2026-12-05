class Solution:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        count = Counter(hand)
        started = deque()  # groups started at each of the last groupSize - 1 values
        open_groups = 0  # groups that still need the current value
        prev = None
        for value in sorted(count):
            copies = count[value]
            if open_groups and value != prev + 1:
                return False  # open groups need the next consecutive value
            if open_groups > copies:
                return False  # more groups waiting than cards available
            started.append(copies - open_groups)  # the surplus cards start new groups
            open_groups = copies
            if len(started) == groupSize:
                open_groups -= started.popleft()  # the groups started groupSize - 1 values ago are complete
            prev = value
        return open_groups == 0
