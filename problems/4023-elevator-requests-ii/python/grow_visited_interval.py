class Solution:
    def elevatorRequests(self, n: int, start: int, requests: List[int]) -> int:
        req = set(requests)
        p = sorted(req | {start})  # the start is a point too (worth nothing if it is not a request)
        m, s = len(p), p.index(start)
        total = len(requests)
        weight = [0] * (m + 1)  # prefix counts of real requests
        for i, x in enumerate(p):
            weight[i + 1] = weight[i] + (x in req)
        at_left, at_right = [0] * m, [0] * m  # cheapest cost to finish from the left / right end of [l, l + len - 1]
        for length in range(m, 0, -1):
            nl, nr = [0] * m, [0] * m
            for l in range(max(0, s - length + 1), min(s, m - length) + 1):  # intervals that contain the start
                r = l + length - 1
                waiting = total - (weight[r + 1] - weight[l])
                if waiting == 0:
                    continue  # nothing left: cost 0
                from_l = from_r = inf
                if l > 0:  # extend to the left; we end at the new left end
                    from_l = min(from_l, (p[l] - p[l - 1]) * waiting + at_left[l - 1])
                    from_r = min(from_r, (p[r] - p[l - 1]) * waiting + at_left[l - 1])
                if r < m - 1:  # extend to the right
                    from_l = min(from_l, (p[r + 1] - p[l]) * waiting + at_right[l])
                    from_r = min(from_r, (p[r + 1] - p[r]) * waiting + at_right[l])
                nl[l], nr[l] = from_l, from_r
            at_left, at_right = nl, nr
        return at_left[s]  # the interval [s, s]: both ends are the start
