class ThroneInheritance:
    def __init__(self, kingName: str):
        self.king = kingName
        self.children = defaultdict(list)  # in birth order
        self.dead = set()

    def birth(self, parentName: str, childName: str) -> None:
        self.children[parentName].append(childName)

    def death(self, name: str) -> None:
        self.dead.add(name)  # keep them in the tree: their children still inherit through them

    def getInheritanceOrder(self) -> List[str]:
        order, stack = [], [self.king]
        while stack:  # pre-order: a person, then each child's whole family, oldest first
            person = stack.pop()
            if person not in self.dead:
                order.append(person)
            stack.extend(reversed(self.children[person]))  # youngest pushed first, so the oldest comes out first
        return order
