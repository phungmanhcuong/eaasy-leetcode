class Solution:
    def ladderLength(self, beginWord: str, endWord: str, wordList: List[str]) -> int:
        unused = set(wordList)  # words not reached yet
        if endWord not in unused:
            return 0
        unused.discard(beginWord)
        level = [beginWord]
        length = 1  # number of words in the sequence so far
        while level:
            nxt = []
            for word in level:
                if word == endWord:
                    return length
                for i in range(len(word)):
                    for c in "abcdefghijklmnopqrstuvwxyz":
                        cand = word[:i] + c + word[i + 1:]
                        if cand in unused:  # in the list and not reached before
                            unused.remove(cand)
                            nxt.append(cand)
            level = nxt
            length += 1
        return 0
