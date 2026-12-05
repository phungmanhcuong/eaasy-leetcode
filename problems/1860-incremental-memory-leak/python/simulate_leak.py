class Solution:
    def memLeak(self, memory1: int, memory2: int) -> List[int]:
        i = 1  # the leak at second i takes i bits
        while max(memory1, memory2) >= i:
            if memory1 >= memory2:  # the stick with more free memory (the first one on ties)
                memory1 -= i
            else:
                memory2 -= i
            i += 1
        return [i, memory1, memory2]  # the crash time and what was left
