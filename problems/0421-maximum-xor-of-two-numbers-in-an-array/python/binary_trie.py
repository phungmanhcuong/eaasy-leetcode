class Solution:
    def findMaximumXOR(self, nums: List[int]) -> int:
        root = {}  # nested dicts: node[0], node[1] are the children
        best = 0
        for x in nums:
            node = root
            for bit in range(30, -1, -1):  # insert x, highest bit first
                node = node.setdefault(x >> bit & 1, {})
            # the best partner for x among the numbers inserted so far (x itself included)
            node = root
            value = 0
            for bit in range(30, -1, -1):
                b = x >> bit & 1
                if 1 - b in node:
                    value |= 1 << bit  # a number with the opposite bit exists: this bit of the XOR is 1
                    node = node[1 - b]
                else:
                    node = node[b]
            if value > best:
                best = value
        return best
