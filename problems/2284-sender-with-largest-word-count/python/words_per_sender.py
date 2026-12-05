class Solution:
    def largestWordCount(self, messages: List[str], senders: List[str]) -> str:
        words = Counter()
        for m, s in zip(messages, senders):
            words[s] += m.count(" ") + 1  # words = spaces + 1
        return max(words, key=lambda s: (words[s], s))  # ties: the larger name
