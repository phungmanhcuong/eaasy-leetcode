def run(args):
    """args: [employees as [id, importance, [subordinate ids]], id]."""
    employees = [Employee(i, imp, list(subs)) for i, imp, subs in args[0]]
    return Solution().getImportance(employees, args[1])
