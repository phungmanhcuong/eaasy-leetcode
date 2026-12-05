class Solution:
    def reconstructQueue(self, people: List[List[int]]) -> List[List[int]]:
        n = len(people)
        queue = [None] * n
        # shortest first; among equal heights, larger k first (so that equal heights count as "taller or equal")
        for h, k in sorted(people, key=lambda p: (p[0], -p[1])):
            free = k  # empty slots to leave in front: they will be filled by taller-or-equal people
            for i in range(n):
                if queue[i] is None:
                    if free == 0:
                        queue[i] = [h, k]
                        break
                    free -= 1
        return queue
