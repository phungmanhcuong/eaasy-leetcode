class Solution:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums2)
        size = max(1, int((n * 2.5) ** 0.5))  # block length
        blocks = (n + size - 1) // size
        val = nums2[:]
        pending = [0] * blocks  # added to every number of the block, not yet written
        count = [Counter() for _ in range(blocks)]
        for i, v in enumerate(val):
            count[i // size][v] += 1
        res = []
        for q in queries:
            if q[0] == 1:
                _, x, y, add = q
                i = x
                while i <= y:
                    b = i // size
                    block_end = min(n, (b + 1) * size) - 1
                    if i == b * size and block_end <= y:
                        pending[b] += add  # the whole block
                        i = block_end + 1
                    else:
                        c = count[b]
                        c[val[i]] -= 1  # one number at a time
                        val[i] += add
                        c[val[i]] += 1
                        i += 1
            else:
                tot = q[1]
                res.append(sum(count[b][tot - a - pending[b]] for a in nums1 for b in range(blocks)))
        return res
