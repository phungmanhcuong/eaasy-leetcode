class Solution:
    def removeComments(self, source: List[str]) -> List[str]:
        text = "\n".join(source)
        # at each position the leftmost alternative that matches wins: a line comment up to the end of its
        # line, or a block comment up to the first closing marker (possibly across lines)
        stripped = re.sub(r"//.*|/\*[\s\S]*?\*/", "", text)
        return [line for line in stripped.split("\n") if line]
