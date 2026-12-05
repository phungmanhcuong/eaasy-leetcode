class Solution:
    def braceExpansionII(self, expression: str) -> List[str]:
        s = expression
        pos = 0

        def parse_union() -> Set[str]:
            """union := term (',' term)*"""
            nonlocal pos
            result = parse_term()
            while pos < len(s) and s[pos] == ",":
                pos += 1
                result |= parse_term()
            return result

        def parse_term() -> Set[str]:
            """term := factor+ ; factor := letter | '{' union '}'"""
            nonlocal pos
            result = {""}
            while pos < len(s) and s[pos] not in ",}":
                if s[pos] == "{":
                    pos += 1  # '{'
                    factor = parse_union()
                    pos += 1  # '}'
                else:
                    factor = {s[pos]}
                    pos += 1
                result = {a + b for a in result for b in factor}  # concatenation of every pair
            return result

        return sorted(parse_union())
