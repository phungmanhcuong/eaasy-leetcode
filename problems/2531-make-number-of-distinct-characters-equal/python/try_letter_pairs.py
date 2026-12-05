class Solution:
    def isItPossible(self, word1: str, word2: str) -> bool:
        c1, c2 = Counter(word1), Counter(word2)
        for a in list(c1):
            for b in list(c2):
                c1[a] -= 1  # word1 gives a, takes b
                c1[b] += 1
                c2[b] -= 1  # word2 gives b, takes a
                c2[a] += 1
                same = sum(v > 0 for v in c1.values()) == sum(v > 0 for v in c2.values())
                c1[a] += 1  # undo
                c1[b] -= 1
                c2[b] += 1
                c2[a] -= 1
                if same:
                    return True
        return False
