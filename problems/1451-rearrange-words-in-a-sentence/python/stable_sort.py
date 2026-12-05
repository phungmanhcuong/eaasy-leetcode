class Solution:
    def arrangeWords(self, text: str) -> str:
        words = sorted(text.lower().split(), key=len)  # sorted() is stable: equal lengths keep their order
        return " ".join(words).capitalize()
