class Solution:
    def entityParser(self, text: str) -> str:
        entities = {"&quot;": '"', "&apos;": "'", "&amp;": "&", "&gt;": ">", "&lt;": "<", "&frasl;": "/"}
        out = []
        i = 0
        while i < len(text):
            if text[i] == "&":
                for name, char in entities.items():
                    if text.startswith(name, i):
                        out.append(char)
                        i += len(name)  # continue after the entity: the result is not parsed again
                        break
                else:
                    out.append("&")
                    i += 1
            else:
                out.append(text[i])
                i += 1
        return "".join(out)
