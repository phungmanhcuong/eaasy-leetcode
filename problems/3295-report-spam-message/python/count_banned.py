class Solution:
    def reportSpam(self, message: List[str], bannedWords: List[str]) -> bool:
        banned = set(bannedWords)
        return sum(1 for w in message if w in banned) >= 2  # repeated words count each time
