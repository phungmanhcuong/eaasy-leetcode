class Solution:
    def shortestSubstrings(self, arr: List[str]) -> List[str]:
        def subs(s: str) -> set:
            return {s[i:j] for i in range(len(s)) for j in range(i + 1, len(s) + 1)}

        owners = Counter()  # substring -> how many strings contain it
        for s in arr:
            owners.update(subs(s))  # count each string once
        res = []
        for s in arr:
            only_mine = [t for t in subs(s) if owners[t] == 1]  # only this string has it
            res.append(min(only_mine, key=lambda t: (len(t), t), default=""))
        return res
