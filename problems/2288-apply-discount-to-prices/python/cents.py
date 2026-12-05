class Solution:
    def discountPrices(self, sentence: str, discount: int) -> str:
        words = sentence.split(" ")
        for i, w in enumerate(words):
            if len(w) > 1 and w[0] == "$" and w[1:].isdigit():  # '$' and then digits only
                cents = int(w[1:]) * (100 - discount)  # exact: no fractions
                words[i] = f"${cents // 100}.{cents % 100:02d}"
        return " ".join(words)
