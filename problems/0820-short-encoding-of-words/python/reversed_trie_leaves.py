class Solution:
    def minimumLengthEncoding(self, words: List[str]) -> int:
        root = {}
        ends = {}  # id of the node where a (distinct) word ends -> (node, length of the word)
        for w in set(words):
            node = root
            for c in reversed(w):  # insert the word backwards: suffixes become prefixes
                node = node.setdefault(c, {})
            ends[id(node)] = (node, len(w))
        # a leaf: no other word extends it to the left
        return sum(length + 1 for node, length in ends.values() if not node)
