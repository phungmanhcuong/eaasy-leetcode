class Solution:
    def isAdditiveNumber(self, num: str) -> bool:
        n = len(num)

        def follows(a: int, b: int, pos: int) -> bool:
            """With the first two numbers fixed, every later number is forced: check that the string spells them."""
            while pos < n:
                a, b = b, a + b  # Python integers are unbounded: no string addition needed
                text = str(b)
                if not num.startswith(text, pos):
                    return False
                pos += len(text)
            return True  # at least one sum was matched, because pos started before the end

        for i in range(1, n - 1):  # the first number is num[:i]
            if i > 1 and num[0] == "0":
                break  # a longer first number would have a leading zero
            for j in range(i + 1, n):  # the second number is num[i:j]
                if j > i + 1 and num[i] == "0":
                    break
                if follows(int(num[:i]), int(num[i:j]), j):
                    return True
        return False
