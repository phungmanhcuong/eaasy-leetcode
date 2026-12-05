class Solution:
    def minMutation(self, startGene: str, endGene: str, bank: List[str]) -> int:
        unused = set(bank)  # valid genes not reached yet
        if endGene not in unused:
            return -1
        unused.discard(startGene)
        level = [startGene]
        steps = 0
        while level:
            steps += 1
            nxt = []
            for gene in level:
                for i, old in enumerate(gene):
                    for c in "ACGT":
                        if c == old:
                            continue
                        cand = gene[:i] + c + gene[i + 1:]
                        if cand in unused:  # a valid gene reached for the first time
                            if cand == endGene:
                                return steps
                            unused.remove(cand)
                            nxt.append(cand)
            level = nxt
        return -1
