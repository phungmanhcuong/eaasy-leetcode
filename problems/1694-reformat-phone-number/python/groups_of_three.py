class Solution:
    def reformatNumber(self, number: str) -> str:
        digits = [c for c in number if c.isdigit()]
        blocks = []
        while len(digits) > 4:  # blocks of 3 while more than 4 digits are left
            blocks.append("".join(digits[:3]))
            digits = digits[3:]
        if len(digits) == 4:
            blocks += ["".join(digits[:2]), "".join(digits[2:])]  # 4 digits: 2 + 2
        else:
            blocks.append("".join(digits))  # 2 or 3 digits: one block
        return "-".join(blocks)
