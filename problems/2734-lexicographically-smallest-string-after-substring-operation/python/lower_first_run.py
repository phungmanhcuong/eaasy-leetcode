class Solution:
    def smallestString(self, s: str) -> str:
        a = list(s)
        i = 0
        while i < len(a) and a[i] == "a":
            i += 1  # lowering an 'a' would make it 'z': skip them
        if i == len(a):
            a[-1] = "z"  # all 'a': the change must happen, so make it as late as possible
            return "".join(a)
        while i < len(a) and a[i] != "a":
            a[i] = chr(ord(a[i]) - 1)  # lower the whole run until the next 'a'
            i += 1
        return "".join(a)
