class Solution:
    def answerString(self, word: str, numFriends: int) -> str:
        if numFriends == 1:
            return word  # the only split is the whole word
        longest = len(word) - numFriends + 1  # the other friends need one letter each
        return max(word[i:i + longest] for i in range(len(word)))  # longer is never worse
