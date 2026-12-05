class Solution:
    def countTriplets(self, arr: List[int]) -> int:
        count = defaultdict(int, {0: 1})  # prefix XOR -> how many times seen
        index_sum = defaultdict(int)  # prefix XOR -> sum of the indexes where it was seen (empty prefix at 0)
        prefix = total = 0
        for k, x in enumerate(arr):
            prefix ^= x
            # each earlier equal prefix at index i gives a zero-XOR block arr[i..k] and k - i choices of j
            total += count[prefix] * k - index_sum[prefix]
            count[prefix] += 1
            index_sum[prefix] += k + 1  # this prefix ends just before index k + 1
        return total
