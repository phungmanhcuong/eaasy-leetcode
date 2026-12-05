class Solution:
    def maxCompatibilitySum(self, students: List[List[int]], mentors: List[List[int]]) -> int:
        m = len(students)
        score = [[sum(a == b for a, b in zip(s, t)) for t in mentors] for s in students]  # shared answers
        best = [-1] * (1 << m)  # best[used mentors]: highest total for the first popcount students
        best[0] = 0
        for used in range(1 << m):
            if best[used] < 0:
                continue
            s = used.bit_count()  # the next student
            if s == m:
                continue
            for t in range(m):
                if not used >> t & 1:
                    nxt = used | 1 << t
                    best[nxt] = max(best[nxt], best[used] + score[s][t])
        return best[-1]
