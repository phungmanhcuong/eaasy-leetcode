class Solution:
    def minOperations(self, target: List[int], arr: List[int]) -> int:
        pos = {v: i for i, v in enumerate(target)}  # target values are all different
        tails = []  # tails[len]: smallest last position of an increasing run of length len + 1
        for x in arr:
            if x in pos:  # numbers not in target are never useful
                i = bisect_left(tails, pos[x])  # strictly increasing runs
                if i == len(tails):
                    tails.append(pos[x])
                else:
                    tails[i] = pos[x]
        return len(target) - len(tails)  # insert every target number not already in the kept subsequence
