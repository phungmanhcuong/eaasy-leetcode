class Solution:
    def scoreOfStudents(self, s: str, answers: List[int]) -> int:
        nums = [int(c) for c in s[::2]]
        ops = s[1::2]
        correct = eval(s)  # Python already does multiplication before addition
        k = len(nums)
        can = [[set() for _ in range(k)] for _ in range(k)]  # can[i][j]: results for numbers i..j
        for i in range(k):
            can[i][i].add(nums[i])
        for length in range(2, k + 1):
            for i in range(k - length + 1):
                j = i + length - 1
                for m in range(i, j):  # the last operator applied sits after number m
                    for a in can[i][m]:
                        for b in can[m + 1][j]:
                            v = a + b if ops[m] == "+" else a * b
                            if v <= 1000:  # answers are at most 1000, and values only grow
                                can[i][j].add(v)
        possible = can[0][k - 1]
        return sum(5 if a == correct else 2 if a in possible else 0 for a in answers)
