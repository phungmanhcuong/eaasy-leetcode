class Solution:
    def backspaceCompare(self, s: str, t: str) -> bool:
        def typed(keys: str) -> List[str]:
            text = []  # a stack of characters
            for c in keys:
                if c != "#":
                    text.append(c)
                elif text:
                    text.pop()  # a backspace on empty text does nothing
            return text

        return typed(s) == typed(t)
