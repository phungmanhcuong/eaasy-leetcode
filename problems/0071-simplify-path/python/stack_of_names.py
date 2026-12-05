class Solution:
    def simplifyPath(self, path: str) -> str:
        names = []
        for part in path.split("/"):
            if part in ("", "."):
                continue  # "//" and "/./" change nothing
            if part == "..":
                if names:
                    names.pop()  # go up one level; at the root there is nothing to remove
            else:
                names.append(part)
        return "/" + "/".join(names)
