class Solution:
    def distinctNames(self, ideas: List[str]) -> int:
        groups = defaultdict(set)  # first letter -> the rest of each word
        for w in ideas:
            groups[w[0]].add(w[1:])
        letters = list(groups)
        total = 0
        for i, a in enumerate(letters):
            for b in letters[i + 1 :]:
                common = len(groups[a] & groups[b])  # swapping these would rebuild an existing word
                total += 2 * (len(groups[a]) - common) * (len(groups[b]) - common)  # both orders count
        return total
