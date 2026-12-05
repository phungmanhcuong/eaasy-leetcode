class Solution:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        need = Counter()  # for each letter, the most copies any word of words2 asks for
        for w in words2:
            need |= Counter(w)  # | on Counters takes the maximum per key
        return [w for w in words1 if not need - Counter(w)]  # nothing of the requirement is left uncovered
