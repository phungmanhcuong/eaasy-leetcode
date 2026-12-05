class Solution:
    def earliestFinishTime(self, landStartTime: List[int], landDuration: List[int],
                           waterStartTime: List[int], waterDuration: List[int]) -> int:
        best = inf
        for ls, ld in zip(landStartTime, landDuration):
            for ws, wd in zip(waterStartTime, waterDuration):
                land_first = max(ls + ld, ws) + wd  # land, then water
                water_first = max(ws + wd, ls) + ld  # water, then land
                best = min(best, land_first, water_first)
        return best
