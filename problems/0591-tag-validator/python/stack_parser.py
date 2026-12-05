class Solution:
    def isValid(self, code: str) -> bool:
        open_tags = []  # names of the tags that are open
        n = len(code)
        i = 0
        while i < n:
            if i > 0 and not open_tags:
                return False  # the root tag has been closed, yet text follows
            if code.startswith("<![CDATA[", i):
                if not open_tags:
                    return False  # CDATA must be inside a tag
                end = code.find("]]>", i + 9)
                if end < 0:
                    return False
                i = end + 3  # everything inside is plain text
            elif code.startswith("</", i):
                end = code.find(">", i + 2)
                if end < 0:
                    return False
                name = code[i + 2:end]
                if not open_tags or open_tags.pop() != name:
                    return False  # must close the innermost open tag
                i = end + 1
            elif code[i] == "<":
                end = code.find(">", i + 1)
                if end < 0:
                    return False
                name = code[i + 1:end]
                if not (1 <= len(name) <= 9 and all("A" <= c <= "Z" for c in name)):
                    return False
                open_tags.append(name)
                i = end + 1
            else:
                if not open_tags:
                    return False  # plain text before the root tag
                i += 1
        return not open_tags
