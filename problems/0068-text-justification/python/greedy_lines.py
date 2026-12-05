class Solution:
    def fullJustify(self, words: List[str], maxWidth: int) -> List[str]:
        res = []
        i = 0
        while i < len(words):
            # 1. take as many words as fit with one space between them: words[i:j]
            j = i
            letters = 0
            while j < len(words) and letters + len(words[j]) + (j - i) <= maxWidth:
                letters += len(words[j])
                j += 1
            gaps = j - i - 1
            if j == len(words) or gaps == 0:
                # 2a. last line, or a single word: left-justified, padded on the right
                line = " ".join(words[i:j]).ljust(maxWidth)
            else:
                # 2b. spread the spaces; the first `extra` gaps get one more
                each, extra = divmod(maxWidth - letters, gaps)
                parts = []
                for k in range(i, j - 1):
                    parts.append(words[k] + " " * (each + (1 if k - i < extra else 0)))
                parts.append(words[j - 1])
                line = "".join(parts)
            res.append(line)
            i = j
        return res
