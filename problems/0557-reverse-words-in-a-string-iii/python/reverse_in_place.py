class Solution:
    def reverseWords(self, s: str) -> str:
        a = list(s)
        start = 0  # first character of the current word
        for i in range(len(a) + 1):
            if i == len(a) or a[i] == " ":  # the word a[start:i] ends here
                a[start:i] = a[start:i][::-1]
                start = i + 1
        return "".join(a)
