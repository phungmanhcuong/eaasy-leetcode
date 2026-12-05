class Solution:
    def getFolderNames(self, names: List[str]) -> List[str]:
        nxt = {}  # name -> the next suffix number worth trying
        res = []
        for name in names:
            chosen = name
            if name in nxt:
                k = nxt[name]
                while f"{name}({k})" in nxt:
                    k += 1  # this suffix is already taken
                chosen = f"{name}({k})"
                nxt[name] = k + 1  # start here next time: lower numbers are all taken
            nxt[chosen] = 1
            res.append(chosen)
        return res
