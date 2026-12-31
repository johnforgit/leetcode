class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        int n = arr.size();
        vector<string> distinctStrings;

        // Iterate through each string in the array
        for (int i = 0; i < n; i++) {
            string currentString = arr[i];
            bool isDistinct = true;

            // Check if the current string is distinct
            for (int j = 0; j < n; j++) {
                if (j == i) continue;  // Skip comparing with itself
                if (arr[j] == currentString) {
                    isDistinct = false;
                    break;
                }
            }

            // If the string is distinct, add it to the vector
            if (isDistinct) {
                distinctStrings.push_back(currentString);
            }
        }

        // Check if there are enough distinct strings
        if (distinctStrings.size() < k) {
            return "";
        }

        return distinctStrings[k - 1];
    }
};


// runtime - 4ms
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        unordered_map<string, int> frequencyMap;

        // First pass: Populate the frequency map
        for (string& str : arr) {
            frequencyMap[str]++;
        }

        // Second pass: Find the k-th distinct string
        for (string& str : arr) {
            // Check if the current string is distinct
            if (frequencyMap[str] == 1) {
                k--;
            }
            // When k reaches 0, we have found the k-th distinct string
            if (k == 0) {
                return str;
            }
        }

        return "";
    }
};


// runtime - 3ms
class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
     unordered_map <string , int> mpp;
        for(int i = 0; i < arr.size(); i++){
                mpp[arr[i]]++;
        }

        int p = 0;
           
        for(int i = 0 ; i <arr.size(); i++){
            if(mpp[arr[i]] == 1){
                p++;
            }

            if(p == k)
            return arr[i];
        }

       

        
        return "";
    }
};