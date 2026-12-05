class Solution:
    def earliestFinishTime(self, landStartTime: List[int], landDuration: List[int],
                           waterStartTime: List[int], waterDuration: List[int]) -> int:
        def one_order(a_start, a_dur, b_start, b_dur) -> int:
            """Ride from group A first, then group B."""
            first_end = min(s + d for s, d in zip(a_start, a_dur))  # ending earlier is never worse
            return min(max(first_end, s) + d for s, d in zip(b_start, b_dur))

        return min(one_order(landStartTime, landDuration, waterStartTime, waterDuration),
                   one_order(waterStartTime, waterDuration, landStartTime, landDuration))
