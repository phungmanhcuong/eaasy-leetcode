class Solution:
    def decodeMessage(self, key: str, message: str) -> str:
        table = {" ": " "}
        for c in key:
            if c not in table:
                table[c] = chr(ord("a") + len(table) - 1)  # the next plain letter, in order of first appearance
        return "".join(table[c] for c in message)
