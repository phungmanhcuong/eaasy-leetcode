class Solution:
    def getMaxRepetitions(self, s1: str, n1: int, s2: str, n2: int) -> int:
        seen = {}  # position in s2 after a copy of s1 -> (copies of s1 consumed, copies of s2 completed)
        j = 0  # position in s2 waiting to be matched
        count = 0  # completed copies of s2
        copy = 0  # copies of s1 consumed
        while copy < n1:
            copy += 1
            for c in s1:
                if c == s2[j]:
                    j += 1
                    if j == len(s2):
                        j = 0
                        count += 1
            if seen is not None and j in seen:
                # the same position in s2 after two different copies: everything in between repeats
                prev_copy, prev_count = seen[j]
                cycle_copies = copy - prev_copy
                cycles = (n1 - copy) // cycle_copies
                copy += cycles * cycle_copies  # skip whole cycles
                count += cycles * (count - prev_count)
                seen = None  # finish the remaining copies by plain simulation
            elif seen is not None:
                seen[j] = (copy, count)
        return count // n2
