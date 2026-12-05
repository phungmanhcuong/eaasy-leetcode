class Solution:
    def groupStrings(self, words: List[str]) -> List[int]:
        n = len(words)
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a: int, b: int) -> None:
            parent[find(a)] = find(b)

        masks = [sum(1 << (ord(c) - 97) for c in w) for w in words]
        owner = {}  # mask -> a word with that mask
        for i, m in enumerate(masks):
            if m in owner:
                union(i, owner[m])  # the same letters: replace a letter by itself
            else:
                owner[m] = i
        wildcard = {}  # mask with one letter removed -> a word
        for i, m in enumerate(masks):
            for b in range(26):
                if m >> b & 1:
                    smaller = m ^ (1 << b)
                    if smaller in owner:
                        union(i, owner[smaller])  # remove one letter (and, the other way round, add one)
                    if smaller in wildcard:
                        union(i, wildcard[smaller])  # both become `smaller` after removing a letter
                    else:
                        wildcard[smaller] = i
        sizes = Counter(find(i) for i in range(n))
        return [len(sizes), max(sizes.values())]
