class Solution:
    def countSequences(self, nums: List[int], k: int) -> int:
        target = []
        for p in (2, 3, 5):  # exponents of 2, 3, 5 in k
            e = 0
            while k % p == 0:
                k //= p
                e += 1
            target.append(e)
        if k != 1:
            return 0  # k has a prime factor no number can make
        vec = {1: (0, 0, 0), 2: (1, 0, 0), 3: (0, 1, 0), 4: (2, 0, 0), 5: (0, 0, 1), 6: (1, 1, 0)}
        ways = Counter({(0, 0, 0): 1})  # val = 1
        for x in nums:
            da, db, dc = vec[x]
            nxt = Counter()
            for (a, b, c), w in ways.items():
                nxt[(a, b, c)] += w  # leave val unchanged
                nxt[(a + da, b + db, c + dc)] += w  # multiply
                nxt[(a - da, b - db, c - dc)] += w  # divide
            ways = nxt
        return ways[tuple(target)]
