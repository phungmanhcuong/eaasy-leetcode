class Solution:
    def validIPAddress(self, queryIP: str) -> str:
        def is_ipv4(ip: str) -> bool:
            parts = ip.split(".")
            if len(parts) != 4:
                return False
            for p in parts:
                # ASCII digits only, at most 3 of them (so the value stays small), no leading zero
                if not (1 <= len(p) <= 3) or any(c not in "0123456789" for c in p):
                    return False
                if (len(p) > 1 and p[0] == "0") or int(p) > 255:
                    return False
            return True

        def is_ipv6(ip: str) -> bool:
            parts = ip.split(":")
            if len(parts) != 8:
                return False
            # one to four hexadecimal digits per group
            return all(1 <= len(p) <= 4 and all(c in "0123456789abcdefABCDEF" for c in p) for p in parts)

        if "." in queryIP:
            return "IPv4" if is_ipv4(queryIP) else "Neither"
        if ":" in queryIP:
            return "IPv6" if is_ipv6(queryIP) else "Neither"
        return "Neither"
