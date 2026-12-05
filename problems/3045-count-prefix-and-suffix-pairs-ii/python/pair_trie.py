class Solution:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        nxt = [{}]  # trie nodes: (front letter, back letter) -> child
        ends = [0]  # how many earlier words end at each node
        pairs = 0
        for w in words:
            node = 0
            for step in zip(w, reversed(w)):  # i-th letter and i-th letter from the end
                if step not in nxt[node]:
                    nxt[node][step] = len(nxt)
                    nxt.append({})
                    ends.append(0)
                node = nxt[node][step]
                pairs += ends[node]  # an earlier word that is a prefix and a suffix of w
            ends[node] += 1
        return pairs
