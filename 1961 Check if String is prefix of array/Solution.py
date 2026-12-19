class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        i = 0
        n = len(s)
        for word in words:
            for ch in word:
                if i < n and ch == s[i]:
                    i += 1
                else:
                    # s ended early or the current character does not match
                    return False
            if i == n:
                # The prefix condition is satisfied
                return True
        # s still has characters left after all words have been traversed
        return False


# runtime - 0ms
class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        prefix = ""
        for word in words:
            prefix += word
            if prefix == s:
                return True
            if len(prefix)>len(s):
                return False
        
        return False

class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        i = 0
        for word in words:
            if not s.startswith(word, i):
                return False
            i += len(word)
            if i == len(s):
                return True

        return False