class Solution:
    def minRemoveToMakeValid(self, s: str) -> str:
        remove = set()
        open_positions = []  # indices of '(' not matched yet
        for i, c in enumerate(s):
            if c == "(":
                open_positions.append(i)
            elif c == ")":
                if open_positions:
                    open_positions.pop()
                else:
                    remove.add(i)  # nothing to close: remove it
        remove.update(open_positions)  # opened but never closed: remove them
        return "".join(c for i, c in enumerate(s) if i not in remove)
