class Solution:
    def restoreIpAddresses(self, s: str) -> List[str]:
        res = []
        parts = []

        def build(pos: int) -> None:
            left = 4 - len(parts)  # parts still to choose
            chars = len(s) - pos  # characters still to use
            if chars < left or chars > 3 * left:
                return  # each part has 1 to 3 digits: this cannot work out
            if left == 0:
                res.append(".".join(parts))  # chars is 0 here, by the test above
                return
            for length in range(1, 4):
                part = s[pos:pos + length]
                if len(part) < length or (length > 1 and part[0] == "0") or int(part) > 255:
                    break  # too short, a leading zero or above 255: longer parts are invalid too
                parts.append(part)
                build(pos + length)
                parts.pop()

        build(0)
        return res
