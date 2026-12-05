class Solution:
    def accountsMerge(self, accounts: List[List[str]]) -> List[List[str]]:
        adj = defaultdict(list)  # e-mail -> e-mails known to belong to the same person
        name_of = {}
        for name, first, *rest in accounts:
            name_of[first] = name
            adj[first]  # make sure a lone e-mail is a node too
            for email in rest:
                name_of[email] = name
                # a star around the account's first e-mail connects all of them with few edges
                adj[first].append(email)
                adj[email].append(first)
        res = []
        seen = set()
        for start in adj:
            if start in seen:
                continue
            seen.add(start)
            component = []
            stack = [start]
            while stack:
                email = stack.pop()
                component.append(email)
                for other in adj[email]:
                    if other not in seen:
                        seen.add(other)
                        stack.append(other)
            res.append([name_of[start]] + sorted(component))
        return res
