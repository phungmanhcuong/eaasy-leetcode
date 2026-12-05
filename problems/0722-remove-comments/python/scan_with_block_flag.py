class Solution:
    def removeComments(self, source: List[str]) -> List[str]:
        res = []
        line = []  # the output line being assembled
        in_block = False
        for s in source:
            i, n = 0, len(s)
            while i < n:
                pair = s[i:i + 2]
                if in_block:
                    if pair == "*/":
                        in_block = False
                        i += 2
                    else:
                        i += 1
                elif pair == "/*":
                    in_block = True
                    i += 2  # skip both characters: the '*' must not be reused to close the comment
                elif pair == "//":
                    break  # the rest of the line is a comment
                else:
                    line.append(s[i])
                    i += 1
            # a line ends here unless a block comment is still open (then the next line continues it)
            if not in_block and line:
                res.append("".join(line))
                line = []
        return res
