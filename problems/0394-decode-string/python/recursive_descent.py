class Solution:
    def decodeString(self, s: str) -> str:
        pos = 0

        def decode() -> str:
            """Decodes from pos up to the end of the string or the ']' closing the current group (not consumed)."""
            nonlocal pos
            parts = []
            while pos < len(s) and s[pos] != "]":
                if s[pos].isdigit():
                    times = 0
                    while s[pos].isdigit():
                        times = times * 10 + int(s[pos])
                        pos += 1
                    pos += 1  # '['
                    inner = decode()
                    pos += 1  # ']'
                    parts.append(inner * times)
                else:
                    parts.append(s[pos])
                    pos += 1
            return "".join(parts)

        return decode()
