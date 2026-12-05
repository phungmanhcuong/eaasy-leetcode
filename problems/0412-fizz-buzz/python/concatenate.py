class Solution:
    def fizzBuzz(self, n: int) -> List[str]:
        rules = [(3, "Fizz"), (5, "Buzz")]  # a new rule is one more entry
        res = []
        for i in range(1, n + 1):
            word = "".join(text for divisor, text in rules if i % divisor == 0)
            res.append(word or str(i))
        return res
