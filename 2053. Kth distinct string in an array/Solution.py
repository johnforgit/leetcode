class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        freq = {}
        for s in arr:
            freq[s] = freq.get(s, 0) + 1

        # second pass - find the kth distinct string
        for s in arr:
            # check if the current string is distinct
            if(freq[s] == 1):
                k -= 1
            # when k reaches 0, we've the kth distinct string
            if k==0:
                return s

        return ""