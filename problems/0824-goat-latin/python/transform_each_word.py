class Solution:
    def toGoatLatin(self, sentence: str) -> str:
        vowels = set("aeiouAEIOU")
        res = []
        for i, word in enumerate(sentence.split(), 1):
            if word[0] not in vowels:
                word = word[1:] + word[0]  # the first letter moves to the end
            res.append(word + "ma" + "a" * i)  # one more 'a' for every word
        return " ".join(res)
