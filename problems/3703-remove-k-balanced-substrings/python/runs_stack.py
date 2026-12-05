class Solution:
    def removeSubstring(self, s: str, k: int) -> str:
        runs = []  # [character, count]
        for c in s:
            if runs and runs[-1][0] == c:
                runs[-1][1] += 1
            else:
                runs.append([c, 1])
            if c == ")" and runs[-1][1] == k and len(runs) > 1 and runs[-2][0] == "(" and runs[-2][1] >= k:
                runs.pop()  # remove k '(' followed by k ')'
                runs[-1][1] -= k
                if runs[-1][1] == 0:
                    runs.pop()
        return "".join(c * cnt for c, cnt in runs)
