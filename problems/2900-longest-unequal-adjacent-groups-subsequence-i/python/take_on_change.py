class Solution:
    def getLongestSubsequence(self, words: List[str], groups: List[int]) -> List[str]:
        # one word from each run of equal groups
        return [w for i, w in enumerate(words) if i == 0 or groups[i] != groups[i - 1]]
