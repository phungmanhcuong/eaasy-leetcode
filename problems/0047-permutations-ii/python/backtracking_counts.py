class Solution:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        left = Counter(nums)  # value -> copies not yet placed
        res = []
        cur = []

        def build() -> None:
            if len(cur) == len(nums):
                res.append(cur[:])
                return
            for value in left:  # each distinct value once per position
                if left[value] == 0:
                    continue
                left[value] -= 1
                cur.append(value)
                build()
                cur.pop()
                left[value] += 1

        build()
        return res
