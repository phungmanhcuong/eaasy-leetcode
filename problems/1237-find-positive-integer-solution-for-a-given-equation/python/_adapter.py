def run(args):
    """args: [function id, z]."""
    function_id, z = args
    return Solution().findSolution(CustomFunction(function_id), z)
