class Solution:
    def numFriendRequests(self, ages: List[int]) -> int:
        a = sorted(ages)
        requests = 0
        for x in a:
            # receivers have an age y with 0.5 * x + 7 < y <= x: 2 * y > x + 14, i.e. y > (x + 14) // 2
            lo = bisect_right(a, (x + 14) // 2)
            hi = bisect_right(a, x)  # one past the last person of age x
            if hi - lo > 1:
                requests += hi - lo - 1  # everyone in the range except the sender
        return requests
