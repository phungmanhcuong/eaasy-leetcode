class Solution:
    def reconstructQueue(self, people: List[List[int]]) -> List[List[int]]:
        queue = []
        # tallest first; among equal heights, smaller k first
        for h, k in sorted(people, key=lambda p: (-p[0], p[1])):
            # everyone already in the queue is at least as tall: exactly k of them must stand in front
            queue.insert(k, [h, k])
        return queue
