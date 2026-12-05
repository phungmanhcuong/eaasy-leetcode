class Solution:
    def maximizeXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        nums = sorted(nums)
        child = [[0, 0]]  # bit trie; node 0 is the root, 0 = missing
        res = [-1] * len(queries)
        nxt = 0
        for qi in sorted(range(len(queries)), key=lambda i: queries[i][1]):  # smallest limit first
            x, limit = queries[qi]
            while nxt < len(nums) and nums[nxt] <= limit:  # add every number allowed now
                node = 0
                for b in range(29, -1, -1):
                    bit = nums[nxt] >> b & 1
                    if not child[node][bit]:
                        child[node][bit] = len(child)
                        child.append([0, 0])
                    node = child[node][bit]
                nxt += 1
            if nxt == 0:
                continue  # no number is small enough: stays -1
            node = xor = 0
            for b in range(29, -1, -1):
                want = (x >> b & 1) ^ 1  # the opposite bit makes this bit of the XOR 1
                if child[node][want]:
                    xor |= 1 << b
                    node = child[node][want]
                else:
                    node = child[node][want ^ 1]
            res[qi] = xor
        return res
