class Solution:
    def isSolvable(self, words: List[str], result: str) -> bool:
        weight = defaultdict(int)
        no_zero = set()
        for w, sign in [(w, 1) for w in words] + [(result, -1)]:
            place = 1
            for c in reversed(w):  # summands count +, the result counts -
                weight[c] += sign * place
                place *= 10
            if len(w) > 1:
                no_zero.add(w[0])  # a number has no leading zero
        order = sorted(weight, key=lambda c: -abs(weight[c]))  # largest weight first: prunes earlier
        rest_abs = [0] * (len(order) + 1)
        for i in range(len(order) - 1, -1, -1):
            rest_abs[i] = rest_abs[i + 1] + abs(weight[order[i]])
        used = [False] * 10

        def search(i: int, total: int) -> bool:
            if abs(total) > 9 * rest_abs[i]:
                return False  # the remaining letters cannot bring the sum back to zero
            if i == len(order):
                return total == 0
            c = order[i]
            for d in range(1 if c in no_zero else 0, 10):
                if not used[d]:
                    used[d] = True
                    if search(i + 1, total + weight[c] * d):
                        return True
                    used[d] = False
            return False

        return search(0, 0)
