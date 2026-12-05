class Solution:
    def groupThePeople(self, groupSizes: List[int]) -> List[List[int]]:
        waiting = defaultdict(list)  # size -> people still waiting for that size
        groups = []
        for person, size in enumerate(groupSizes):
            waiting[size].append(person)
            if len(waiting[size]) == size:
                groups.append(waiting.pop(size))  # full: this group is finished
        return groups
