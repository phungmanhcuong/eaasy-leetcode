class Solution:
    def mergeCharacters(self, s: str, k: int) -> str:
        t = list(s)
        merged = True
        while merged:
            merged = False
            for i in range(len(t)):  # smallest left index first
                for j in range(i + 1, min(len(t), i + k + 1)):  # then smallest right index
                    if t[i] == t[j]:
                        del t[j]  # the right one merges into the left
                        merged = True
                        break
                if merged:
                    break
        return "".join(t)
