class Solution {
public:
    string resultingString(string s) {
        std::string ans;
        for(char c:s) {
            if(ans.empty()) {
                ans += c;
                continue;
            }
            int diff = (c-ans.back() + 26)%26;
            if(diff == 1 || diff == 25) {
                ans.pop_back();
            } else {
                ans += c;
            }
        }
        return ans;   
    }
};