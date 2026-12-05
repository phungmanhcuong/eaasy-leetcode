class Solution:
    def largestString(self, nums: List[int]) -> List[str]:
        res = []
        for x in nums:
            z_count, rest = divmod(x, 1 << 25)  # 'z' stands for 2^25 letters and cannot grow
            letters = ["z"] * z_count
            for c in range(24, -1, -1):  # the rest in binary, biggest letter first
                if rest >> c & 1:
                    letters.append(chr(97 + c))
            res.append("".join(letters))
        return res
