class Solution:
    def minValidStrings(self, words: List[str], target: str) -> int:
        trie = [{}]  # trie[node][letter] = child
        for w in words:
            node = 0
            for c in w:
                if c not in trie[node]:
                    trie[node][c] = len(trie)
                    trie.append({})
                node = trie[node][c]
        n = len(target)
        best = [0] + [inf] * n  # best[i]: fewest pieces for target[:i]
        for i in range(n):
            if best[i] == inf:
                continue
            node = 0
            for j in range(i, n):  # every prefix of a word is a valid piece
                node = trie[node].get(target[j])
                if node is None:
                    break
                best[j + 1] = min(best[j + 1], best[i] + 1)
        return -1 if best[n] == inf else best[n]
