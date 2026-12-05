class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        unused = set(wordList)
        if endWord not in unused:
            return []
        unused.discard(beginWord)
        parents = defaultdict(list)  # word -> the words one layer earlier that lead to it
        layer = {beginWord}
        found = False
        while layer and not found:
            nxt = set()
            for word in layer:
                for i in range(len(word)):
                    for c in "abcdefghijklmnopqrstuvwxyz":
                        cand = word[:i] + c + word[i + 1:]
                        if cand in unused:  # not reached in an EARLIER layer
                            nxt.add(cand)
                            parents[cand].append(word)
                            if cand == endWord:
                                found = True
            unused -= nxt  # only now: several words of this layer may share a successor
            layer = nxt
        if not found:
            return []

        res = []
        path = [endWord]

        def collect(word: str) -> None:
            """Walks from the end word back to the begin word along recorded predecessors."""
            if word == beginWord:
                res.append(path[::-1])
                return
            for parent in parents[word]:
                path.append(parent)
                collect(parent)
                path.pop()

        collect(endWord)
        return res
