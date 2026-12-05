class Solution:
    def lengthLongestPath(self, input: str) -> int:
        # length_at[d]: length of the path down to the current entry at depth d, including a trailing '/'
        length_at = {0: 0}
        best = 0
        for line in input.split("\n"):
            name = line.lstrip("\t")
            depth = len(line) - len(name)  # number of leading tabs
            if "." in name:
                best = max(best, length_at[depth] + len(name))  # a file: the path ends here
            else:
                length_at[depth + 1] = length_at[depth] + len(name) + 1  # a directory: children add after "name/"
        return best
