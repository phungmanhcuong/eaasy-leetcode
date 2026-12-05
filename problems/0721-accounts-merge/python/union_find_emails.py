class Solution:
    def accountsMerge(self, accounts: List[List[str]]) -> List[List[str]]:
        parent = list(range(len(accounts)))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        owner = {}  # e-mail -> first account that listed it
        for i, account in enumerate(accounts):
            for email in account[1:]:
                if email in owner:
                    parent[find(i)] = find(owner[email])  # a shared e-mail: the same person
                else:
                    owner[email] = i
        groups = defaultdict(list)  # root account -> its e-mails
        for email, i in owner.items():
            groups[find(i)].append(email)
        return [[accounts[root][0]] + sorted(emails) for root, emails in groups.items()]
