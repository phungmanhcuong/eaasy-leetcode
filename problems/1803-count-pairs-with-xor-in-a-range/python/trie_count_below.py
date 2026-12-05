class Solution:
    def countPairs(self, nums: List[int], low: int, high: int) -> int:
        bits = 15  # values are below 2^15

        def pairs_below(limit: int) -> int:
            """Pairs i < j with nums[i] ^ nums[j] < limit."""
            child = [[0, 0]]
            count = [0]  # how many numbers pass through each trie node
            pairs = 0
            for x in nums:
                node = 0
                for b in range(bits - 1, -1, -1):
                    xb = x >> b & 1
                    if limit >> b & 1:
                        same = child[node][xb]  # same bit here: this XOR bit is 0 < 1, all of them count
                        if same:
                            pairs += count[same]
                        node = child[node][xb ^ 1]  # XOR bit 1: still equal to the limit so far
                    else:
                        node = child[node][xb]  # XOR bit must be 0 to stay below
                    if not node:
                        break
                node = 0
                for b in range(bits - 1, -1, -1):  # insert x
                    bit = x >> b & 1
                    if not child[node][bit]:
                        child[node][bit] = len(child)
                        child.append([0, 0])
                        count.append(0)
                    node = child[node][bit]
                    count[node] += 1
            return pairs

        return pairs_below(high + 1) - pairs_below(low)
