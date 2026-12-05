class Solution:
    def numFriendRequests(self, ages: List[int]) -> int:
        count = Counter(ages)
        requests = 0
        for x, cx in count.items():  # the sender's age
            for y, cy in count.items():  # the receiver's age
                if y > x or 2 * y <= x + 14:
                    continue  # rule 2, and rule 1 written without fractions
                # rule 3 (y > 100 and x < 100) can never hold together with y <= x
                requests += cx * cy
                if x == y:
                    requests -= cx  # nobody sends a request to themselves
        return requests
