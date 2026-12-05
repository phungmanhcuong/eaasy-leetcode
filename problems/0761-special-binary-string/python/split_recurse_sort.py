class Solution:
    def makeLargestSpecial(self, s: str) -> str:
        blocks = []
        balance = start = 0
        for i, c in enumerate(s):
            balance += 1 if c == "1" else -1
            if balance == 0:  # a top-level special block ends here: 1 + inside + 0
                blocks.append("1" + self.makeLargestSpecial(s[start + 1:i]) + "0")
                start = i + 1
        return "".join(sorted(blocks, reverse=True))  # adjacent blocks may be swapped freely: largest first
