class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        int i = 0;
        int n = s.size();
        for (const string& word : words) {
            for (char ch : word) {
                if (i < n && ch == s[i]) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
};


// runtime - 0ms
class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string x="";
        for(int i=0;i<words.size();i++)
        {
            x+=words[i];
            if(x==s)
            {
                return 1;
            }
        }
        return 0;
    }
};


class Solution {
public:
    bool isPrefixString(string s, vector<string>& words) {
        string_view rest = s;
        for (auto& word : words) {
            if (!rest.starts_with(word))
                return false;
            rest.remove_prefix(word.size());
            if (rest.empty())
                return true;
        }

        return false;
    }
};