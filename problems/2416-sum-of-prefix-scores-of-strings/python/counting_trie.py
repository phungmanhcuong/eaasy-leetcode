class Solution:
    def sumPrefixScores(self, words: List[str]) -> List[int]:
        root = {}
        for w in words:
            node = root
            for c in w:
                node = node.setdefault(c, {"#": 0})
                node["#"] += 1  # how many words have this prefix
        res = []
        for w in words:
            node, score = root, 0
            for c in w:
                node = node[c]
                score += node["#"]  # every word sharing this prefix adds 1
            res.append(score)
        return res
