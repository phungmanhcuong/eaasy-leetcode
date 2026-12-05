class Solution:
    def isLongPressedName(self, name: str, typed: str) -> bool:
        i = 0  # next character of name to be matched
        for j, c in enumerate(typed):
            if i < len(name) and name[i] == c:
                i += 1  # a regular key press
            elif j == 0 or c != typed[j - 1]:
                return False  # neither the expected character nor a repeat of the previous one
        return i == len(name)  # the whole name was typed
