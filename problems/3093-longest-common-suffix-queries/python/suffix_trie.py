class Solution:
    def stringIndices(self, wordsContainer: List[str], wordsQuery: List[str]) -> List[int]:
        nxt = [{}]  # trie children per node
        best = [0]  # best container word through each node: shortest, then earliest

        def better(a: int, b: int) -> int:
            return b if len(wordsContainer[b]) < len(wordsContainer[a]) else a

        for w, s in enumerate(wordsContainer):
            node = 0
            best[0] = better(best[0], w)
            for c in reversed(s):  # backwards: suffixes become prefixes
                if c not in nxt[node]:
                    nxt[node][c] = len(nxt)
                    nxt.append({})
                    best.append(w)
                node = nxt[node][c]
                best[node] = better(best[node], w)
        res = []
        for s in wordsQuery:
            node = 0
            for c in reversed(s):
                if c not in nxt[node]:
                    break
                node = nxt[node][c]  # longest shared suffix so far
            res.append(best[node])
        return res
