class Solution:
    def primeSubarray(self, nums: List[int], k: int) -> int:
        limit = 50_001
        prime = [False, False] + [True] * (limit - 2)
        for i in range(2, int(limit ** 0.5) + 1):
            if prime[i]:
                prime[i * i::i] = [False] * len(prime[i * i::i])
        max_q, min_q = deque(), deque()  # prime positions with values going down / going up
        left = 0  # leftmost allowed start
        last = second_last = -1  # the latest two prime positions
        count = 0
        for r, x in enumerate(nums):
            if prime[x]:
                second_last, last = last, r
                while max_q and nums[max_q[-1]] <= x:
                    max_q.pop()
                max_q.append(r)
                while min_q and nums[min_q[-1]] >= x:
                    min_q.pop()
                min_q.append(r)
                while nums[max_q[0]] - nums[min_q[0]] > k:  # primes too far apart
                    drop = min(max_q[0], min_q[0])  # the older extreme leaves
                    left = drop + 1
                    if max_q[0] == drop:
                        max_q.popleft()
                    if min_q[0] == drop:
                        min_q.popleft()
            if second_last >= left:  # start in left .. second_last keeps two primes
                count += second_last - left + 1
        return count
