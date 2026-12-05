class Solution:
    def reverseWords(self, s: str) -> str:
        a = list(s)  # Python strings cannot be changed in place; a list of characters can

        # remove leading, trailing and repeated spaces in place
        write = 0
        for ch in a:
            if ch != " ":
                a[write] = ch
                write += 1
            elif write > 0 and a[write - 1] != " ":
                a[write] = " "  # keep one space after a word
                write += 1
        n = write - 1 if write > 0 and a[write - 1] == " " else write  # drop a trailing space

        def reverse(lo: int, hi: int) -> None:
            while lo < hi:
                a[lo], a[hi] = a[hi], a[lo]
                lo += 1
                hi -= 1

        reverse(0, n - 1)  # the words are now in the right order, each spelled backwards
        start = 0
        while start < n:
            end = start
            while end < n and a[end] != " ":
                end += 1
            reverse(start, end - 1)  # spell this word forwards again
            start = end + 1
        return "".join(a[:n])
