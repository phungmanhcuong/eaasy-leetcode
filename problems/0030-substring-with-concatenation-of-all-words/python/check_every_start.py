class Solution:
    def findSubstring(self, s: str, words: List[str]) -> List[int]:
        length, total = len(words[0]), len(words[0]) * len(words)
        need = Counter(words)
        res = []
        for start in range(len(s) - total + 1):
            have = Counter()
            for pos in range(start, start + total, length):
                w = s[pos:pos + length]
                have[w] += 1
                if have[w] > need[w]:
                    break  # unknown word, or one copy too many
            else:
                res.append(start)
        return res
