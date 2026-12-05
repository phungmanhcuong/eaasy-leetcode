class Solution:
    def longestStrChain(self, words: List[str]) -> int:
        chain = {}  # word -> longest chain ending with it
        for word in sorted(words, key=len):
            # every word obtained by deleting one letter is a possible predecessor
            chain[word] = 1 + max(chain.get(word[:i] + word[i + 1 :], 0) for i in range(len(word)))
        return max(chain.values())
