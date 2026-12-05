class Solution:
    def xorQueries(self, arr: List[int], queries: List[List[int]]) -> List[int]:
        prefix = [0]  # prefix[i]: XOR of arr[:i]
        for x in arr:
            prefix.append(prefix[-1] ^ x)
        # the shared part before `left` cancels out, because x ^ x = 0
        return [prefix[right + 1] ^ prefix[left] for left, right in queries]
