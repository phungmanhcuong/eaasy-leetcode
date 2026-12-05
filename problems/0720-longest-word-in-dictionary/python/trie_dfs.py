class Solution:
    def longestWord(self, words: List[str]) -> str:
        root = {}
        for w in words:
            node = root
            for c in w:
                node = node.setdefault(c, {})
            node["$"] = w  # the word that ends here
        best = ""
        stack = [root]
        while stack:
            node = stack.pop()
            for c, child in node.items():
                if c == "$" or "$" not in child:
                    continue  # the prefix ending at child is not a word: nothing below can be built
                word = child["$"]
                if len(word) > len(best) or (len(word) == len(best) and word < best):
                    best = word
                stack.append(child)
        return best
