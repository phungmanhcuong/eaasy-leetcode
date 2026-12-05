def run(args):
    """args: [serialised text]. Returns the parsed structure as plain integers and lists."""

    def plain(ni):
        if ni.isInteger():
            return ni.getInteger()
        return [plain(e) for e in ni.getList()]

    return plain(Solution().deserialize(args[0]))
