class Solution:
    def countOfAtoms(self, formula: str) -> str:
        counts = defaultdict(int)
        mult = [1]  # product of the multipliers of the enclosing groups
        i = len(formula) - 1
        while i >= 0:
            end = i
            while formula[i].isdigit():
                i -= 1  # a number, if present, is read first when coming from the right
            num = int(formula[i + 1:end + 1]) if i < end else 1
            c = formula[i]
            if c == ")":
                mult.append(mult[-1] * num)  # everything inside is multiplied by num as well
                i -= 1
            elif c == "(":
                mult.pop()
                i -= 1
            else:
                last = i
                while formula[i].islower():
                    i -= 1  # back to the upper-case letter that starts the name
                counts[formula[i:last + 1]] += num * mult[-1]
                i -= 1
        return "".join(name + (str(counts[name]) if counts[name] > 1 else "") for name in sorted(counts))
