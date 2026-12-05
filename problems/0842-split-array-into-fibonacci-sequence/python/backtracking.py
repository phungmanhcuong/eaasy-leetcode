class Solution:
    def splitIntoFibonacci(self, num: str) -> List[int]:
        limit = 2 ** 31 - 1
        seq = []

        def build(pos: int) -> bool:
            if pos == len(num):
                return len(seq) >= 3
            value = 0
            for end in range(pos, len(num)):
                if end > pos and num[pos] == "0":
                    break  # no leading zeros
                value = value * 10 + int(num[end])
                if value > limit:
                    break
                if len(seq) >= 2:
                    need = seq[-1] + seq[-2]
                    if value < need:
                        continue  # too small yet: take more digits
                    if value > need:
                        break  # already too large: more digits only make it larger
                seq.append(value)
                if build(end + 1):
                    return True
                seq.pop()
            return False

        return seq if build(0) else []
