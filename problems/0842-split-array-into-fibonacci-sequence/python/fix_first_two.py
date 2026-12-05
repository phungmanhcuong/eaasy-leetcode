class Solution:
    def splitIntoFibonacci(self, num: str) -> List[int]:
        limit = 2 ** 31 - 1
        n = len(num)
        for i in range(1, min(10, n) + 1):  # the first number is num[:i]
            if i > 1 and num[0] == "0":
                break  # a leading zero is allowed only for the number 0
            first = int(num[:i])
            if first > limit:
                break
            for j in range(i + 1, min(i + 10, n) + 1):  # the second number is num[i:j]
                if j - i > 1 and num[i] == "0":
                    break
                second = int(num[i:j])
                if second > limit:
                    break
                # with the first two numbers fixed, every further number is forced
                seq = [first, second]
                pos = j
                while pos < n:
                    nxt = seq[-1] + seq[-2]
                    text = str(nxt)
                    if nxt > limit or not num.startswith(text, pos):
                        break
                    seq.append(nxt)
                    pos += len(text)
                if pos == n and len(seq) >= 3:
                    return seq
        return []
