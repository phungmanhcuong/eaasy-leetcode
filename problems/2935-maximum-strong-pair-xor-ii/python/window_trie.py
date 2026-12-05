class Solution:
    def maximumStrongPairXor(self, nums: List[int]) -> int:
        bits = 20  # numbers are below 2^20
        child = [[0, 0]]
        count = [0]  # how many window numbers pass through each trie node

        def change(x: int, delta: int) -> None:
            node = 0
            for b in range(bits - 1, -1, -1):
                bit = x >> b & 1
                if not child[node][bit]:
                    child[node][bit] = len(child)
                    child.append([0, 0])
                    count.append(0)
                node = child[node][bit]
                count[node] += delta

        def best_xor(y: int) -> int:
            node = result = 0
            for b in range(bits - 1, -1, -1):
                want = (y >> b & 1) ^ 1  # the opposite bit gives a 1 in the XOR
                nxt = child[node][want]
                if nxt and count[nxt] > 0:
                    result |= 1 << b
                    node = nxt
                else:
                    node = child[node][want ^ 1]
            return result

        a = sorted(nums)
        best = left = 0
        for y in a:  # y is the larger number of the pair
            change(y, 1)
            while 2 * a[left] < y:  # too small to pair with y (or anything after it)
                change(a[left], -1)
                left += 1
            best = max(best, best_xor(y))
        return best
