class Solution:
    def minimumDeletions(self, s: str) -> int:
        deletions = bs = 0  # fewest deletions for the part read so far; 'b's read so far
        for c in s:
            if c == "b":
                bs += 1  # a 'b' at the end never breaks the rule
            else:
                deletions = min(deletions + 1, bs)  # delete this 'a', or delete every 'b' before it
        return deletions
