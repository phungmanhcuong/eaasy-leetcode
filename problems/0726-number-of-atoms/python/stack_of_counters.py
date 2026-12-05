class Solution:
    def countOfAtoms(self, formula: str) -> str:
        stack = [defaultdict(int)]  # the counts of the groups currently open; the innermost on top
        i, n = 0, len(formula)

        def read_number() -> int:
            nonlocal i
            start = i
            while i < n and formula[i].isdigit():
                i += 1
            return int(formula[start:i]) if i > start else 1

        while i < n:
            c = formula[i]
            if c == "(":
                stack.append(defaultdict(int))
                i += 1
            elif c == ")":
                i += 1
                mult = read_number()
                group = stack.pop()
                for name, count in group.items():
                    stack[-1][name] += count * mult
            else:
                start = i
                i += 1
                while i < n and formula[i].islower():
                    i += 1  # an element: one upper-case letter, then lower-case letters
                name = formula[start:i]
                stack[-1][name] += read_number()
        counts = stack[0]
        return "".join(name + (str(counts[name]) if counts[name] > 1 else "") for name in sorted(counts))
