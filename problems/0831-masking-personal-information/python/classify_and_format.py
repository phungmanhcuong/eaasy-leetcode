class Solution:
    def maskPII(self, s: str) -> str:
        if "@" in s:
            name, domain = s.lower().split("@")
            # first letter, five stars whatever the real length, last letter of the name, then the domain
            return f"{name[0]}*****{name[-1]}@{domain}"
        digits = [c for c in s if c.isdigit()]
        local = "***-***-" + "".join(digits[-4:])
        country = len(digits) - 10  # digits of the country code
        return local if country == 0 else "+" + "*" * country + "-" + local
