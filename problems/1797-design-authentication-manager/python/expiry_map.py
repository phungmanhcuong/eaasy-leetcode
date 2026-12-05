class AuthenticationManager:
    def __init__(self, timeToLive: int):
        self.ttl = timeToLive
        self.expires = {}  # token -> time it expires

    def generate(self, tokenId: str, currentTime: int) -> None:
        self.expires[tokenId] = currentTime + self.ttl

    def renew(self, tokenId: str, currentTime: int) -> None:
        if self.expires.get(tokenId, 0) > currentTime:  # only a token that is still alive can be renewed
            self.expires[tokenId] = currentTime + self.ttl

    def countUnexpiredTokens(self, currentTime: int) -> int:
        return sum(e > currentTime for e in self.expires.values())  # expiring right now counts as gone
