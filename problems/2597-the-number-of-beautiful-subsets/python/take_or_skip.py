class Solution:
    def beautifulSubsets(self, nums: List[int], k: int) -> int:
        chosen = Counter()  # value -> copies taken

        def count(i: int) -> int:
            if i == len(nums):
                return 1
            total = count(i + 1)  # skip nums[i]
            x = nums[i]
            if not chosen[x - k] and not chosen[x + k]:
                chosen[x] += 1  # take it: no partner k away
                total += count(i + 1)
                chosen[x] -= 1
            return total

        return count(0) - 1  # without the empty subset
