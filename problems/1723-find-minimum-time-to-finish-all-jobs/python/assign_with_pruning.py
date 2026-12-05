class Solution:
    def minimumTimeRequired(self, jobs: List[int], k: int) -> int:
        jobs = sorted(jobs, reverse=True)  # largest jobs first: prune sooner
        load = [0] * k
        best = sum(jobs)

        def assign(i: int, current_max: int) -> None:
            nonlocal best
            if current_max >= best:
                return  # cannot beat the best answer found
            if i == len(jobs):
                best = current_max
                return
            tried = set()  # workers with the same load give the same result
            for w in range(k):
                if load[w] in tried:
                    continue
                tried.add(load[w])
                load[w] += jobs[i]
                assign(i + 1, max(current_max, load[w]))
                load[w] -= jobs[i]
                if load[w] == 0:
                    break  # all empty workers are alike: trying one is enough

        assign(0, 0)
        return best
