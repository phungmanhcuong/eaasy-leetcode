class Solution:
    def isAlienSorted(self, words: List[str], order: str) -> bool:
        rank = {c: i for i, c in enumerate(order)}
        for a, b in zip(words, words[1:]):
            for x, y in zip(a, b):
                if x != y:
                    if rank[x] > rank[y]:
                        return False  # the first difference decides
                    break
            else:
                if len(a) > len(b):
                    return False  # b is a proper prefix of a: the longer word may not come first
        return True
