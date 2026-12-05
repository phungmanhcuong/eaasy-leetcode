class Solution:
    def findSecretWord(self, words: List[str], master: 'Master') -> None:
        def matches(a: str, b: str) -> int:
            return sum(x == y for x, y in zip(a, b))

        def pick(candidates: List[str]) -> str:
            """The candidate for which the largest group of equally-answering candidates is smallest."""
            best, best_worst = candidates[0], inf
            for g in candidates:
                group = [0] * 7  # group[m]: candidates that would make the reply m if they were the secret
                for w in candidates:
                    group[matches(g, w)] += 1
                worst = max(group[:6])  # a reply of 6 ends the game: it is not a bad case
                if worst < best_worst:
                    best, best_worst = g, worst
            return best

        candidates = list(words)
        while candidates:
            guess = pick(candidates)
            reply = master.guess(guess)
            if reply == len(guess):
                return  # found
            # the secret must agree with the guess in exactly `reply` positions
            candidates = [w for w in candidates if matches(guess, w) == reply]
