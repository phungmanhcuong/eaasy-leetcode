class Solution:
    def answerQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        sums = list(accumulate(sorted(nums)))  # sums[i]: the sum of the i + 1 smallest numbers
        return [bisect_right(sums, q) for q in queries]  # how many fit under the limit
