class Solution:
    def majorityFrequencyGroup(self, s: str) -> str:
        groups = defaultdict(list)  # count -> letters with that count
        for c, k in Counter(s).items():
            groups[k].append(c)
        k = max(groups, key=lambda f: (len(groups[f]), f))  # more letters, then the higher count
        return "".join(groups[k])
