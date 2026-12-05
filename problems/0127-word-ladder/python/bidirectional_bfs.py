class Solution:
    def ladderLength(self, beginWord: str, endWord: str, wordList: List[str]) -> int:
        unused = set(wordList)
        if endWord not in unused:
            return 0
        unused -= {beginWord, endWord}
        front, back = {beginWord}, {endWord}
        length = 2  # words on a path that joins the two frontiers directly
        while front:
            if len(front) > len(back):
                front, back = back, front  # always expand the smaller side
            nxt = set()
            for word in front:
                for i in range(len(word)):
                    for c in "abcdefghijklmnopqrstuvwxyz":
                        cand = word[:i] + c + word[i + 1:]
                        if cand in back:
                            return length  # the two searches meet
                        if cand in unused:
                            unused.remove(cand)
                            nxt.add(cand)
            front = nxt
            length += 1
        return 0
