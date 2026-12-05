class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        n1, n2 = len(s1), len(s2)

        @cache
        def can(i: int, j: int, diff: int) -> bool:
            """diff > 0: s1 has diff wildcard letters not yet matched; diff < 0: s2 has -diff."""
            if i == n1 and j == n2:
                return diff == 0
            if i < n1 and s1[i].isdigit():
                value, k = 0, i
                while k < n1 and s1[k].isdigit():  # take the next 1, 2 or 3 digits as one number
                    value = value * 10 + int(s1[k])
                    k += 1
                    if can(k, j, diff + value):
                        return True
                return False
            if j < n2 and s2[j].isdigit():
                value, k = 0, j
                while k < n2 and s2[k].isdigit():
                    value = value * 10 + int(s2[k])
                    k += 1
                    if can(i, k, diff - value):
                        return True
                return False
            if diff > 0:
                return j < n2 and can(i, j + 1, diff - 1)  # a wildcard of s1 matches s2's letter
            if diff < 0:
                return i < n1 and can(i + 1, j, diff + 1)  # a wildcard of s2 matches s1's letter
            return i < n1 and j < n2 and s1[i] == s2[j] and can(i + 1, j + 1, 0)

        return can(0, 0, 0)
