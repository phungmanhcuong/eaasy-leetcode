class Solution:
    def minMutation(self, startGene: str, endGene: str, bank: List[str]) -> int:
        used = [False] * len(bank)
        level = [startGene]
        steps = 0
        while level:
            steps += 1
            nxt = []
            for gene in level:
                for k, cand in enumerate(bank):
                    if not used[k] and sum(a != b for a, b in zip(gene, cand)) == 1:
                        if cand == endGene:
                            return steps
                        used[k] = True
                        nxt.append(cand)
            level = nxt
        return -1
