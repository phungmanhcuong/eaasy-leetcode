class Solution:
    def simplifyPath(self, path: str) -> str:
        out = []  # the names of the canonical path so far
        n = len(path)
        i = 0
        while i < n:
            while i < n and path[i] == "/":
                i += 1  # skip a run of slashes
            start = i
            while i < n and path[i] != "/":
                i += 1  # path[start:i] is one name
            name = path[start:i]
            if name in ("", "."):
                continue
            if name == "..":
                if out:
                    out.pop()
            else:
                out.append(name)
        return "/" + "/".join(out)
