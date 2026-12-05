class Solution:
    def mergeTriplets(self, triplets: List[List[int]], target: List[int]) -> bool:
        reached = set()
        for t in triplets:
            if all(a <= b for a, b in zip(t, target)):  # otherwise merging it would overshoot forever
                reached |= {i for i in range(3) if t[i] == target[i]}
        return len(reached) == 3
