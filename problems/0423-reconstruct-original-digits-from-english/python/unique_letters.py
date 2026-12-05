class Solution:
    def originalDigits(self, s: str) -> str:
        letters = Counter(s)
        count = [0] * 10
        # letters that occur in exactly one digit word
        count[0] = letters["z"]  # zero
        count[2] = letters["w"]  # two
        count[4] = letters["u"]  # four
        count[6] = letters["x"]  # six
        count[8] = letters["g"]  # eight
        # letters that become unique once the digits above are accounted for
        count[3] = letters["h"] - count[8]  # h: three, eight
        count[5] = letters["f"] - count[4]  # f: five, four
        count[7] = letters["s"] - count[6]  # s: seven, six
        count[1] = letters["o"] - count[0] - count[2] - count[4]  # o: one, zero, two, four
        count[9] = letters["i"] - count[5] - count[6] - count[8]  # i: nine, five, six, eight
        return "".join(str(d) * count[d] for d in range(10))
