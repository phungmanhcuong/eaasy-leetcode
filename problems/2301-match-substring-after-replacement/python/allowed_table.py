class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: List[List[str]]) -> bool:
        allowed = set(map(tuple, mappings))  # (old letter, new letter)
        k = len(sub)
        return any(all(a == b or (a, b) in allowed for a, b in zip(sub, s[start : start + k]))  # same or swappable
                   for start in range(len(s) - k + 1))
