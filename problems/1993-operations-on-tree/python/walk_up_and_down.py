class LockingTree:
    def __init__(self, parent: List[int]):
        self.parent = parent
        self.locked_by = [0] * len(parent)  # 0: not locked; otherwise the user
        self.children = defaultdict(list)
        for i, p in enumerate(parent):
            if p != -1:
                self.children[p].append(i)

    def lock(self, num: int, user: int) -> bool:
        if self.locked_by[num]:
            return False
        self.locked_by[num] = user
        return True

    def unlock(self, num: int, user: int) -> bool:
        if self.locked_by[num] != user:
            return False  # only the user who locked it can unlock it
        self.locked_by[num] = 0
        return True

    def upgrade(self, num: int, user: int) -> bool:
        v = num
        while v != -1:
            if self.locked_by[v]:
                return False  # the node itself or an ancestor is locked
            v = self.parent[v]
        locked, stack = [], list(self.children[num])
        while stack:  # find every locked descendant
            v = stack.pop()
            if self.locked_by[v]:
                locked.append(v)
            stack.extend(self.children[v])
        if not locked:
            return False  # needs at least one locked descendant
        for v in locked:
            self.locked_by[v] = 0
        self.locked_by[num] = user
        return True
