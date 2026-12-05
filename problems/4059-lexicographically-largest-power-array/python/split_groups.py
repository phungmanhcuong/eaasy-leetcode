class Solution:
    def largestPower(self, nums: List[int]) -> List[int]:
        groups = [list(nums)]  # the order so far: groups in a fixed order, free order inside
        power = []
        for i in range(15):
            bit, run = 14 - i, 0
            for g, group in enumerate(groups):
                with_bit = [x for x in group if x >> bit & 1]
                without = [x for x in group if not x >> bit & 1]
                run += len(with_bit)
                if not without:
                    continue  # the whole group has this bit: the run goes on into the next group
                if with_bit:
                    groups[g:g + 1] = [with_bit, without]  # put this bit's numbers first inside the group
                break  # the run stops inside this group
            power.append(run)
        return power
