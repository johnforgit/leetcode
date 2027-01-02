class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> count;
        for (int value : nums) {
            ++count[value];
        }

        int n = static_cast<int>(nums.size());
        vector<vector<int>> buckets(n + 1);

        for (const auto& entry : count) {
            buckets[entry.second].push_back(entry.first);
        }

        vector<int> top;
        for (int times = n; times > 0; --times) {
            for (int value : buckets[times]) {
                top.push_back(value);
                if (top.size() == static_cast<size_t>(k)) {
                    return top;
                }
            }
        }

        return top;
    }
};



// runtime - 0ms
class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        int n = nums.size();
        unordered_map<int,int> mp;
        for(int i = 0; i < n; i++){
            mp[nums[i]]++;
        }
        vector<pair<int,int>> res(mp.begin(), mp.end());
        sort(res.begin(), res.end(), [](auto& a, auto& b){
            return a.second > b.second;
        });
        vector<int> ans;
        for(int i=0; i < k; i++){
            ans.push_back(res[i].first);
        }
        return ans;
    }
};



// runtime - 1ms
class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> freq;

        for (auto num : nums) {
            freq[num]++;
        }

        vector<pair<int, int>> freqV;
        for (auto [k, v] : freq) {
            freqV.push_back({k, v});
        }

        sort(freqV.begin(), freqV.end(), [](pair<int, int>& a, pair<int, int>& b) {
            return a.second > b.second;
        });

        vector<int> result;

        for (int i = 0; i < k; i++) {
            result.push_back(freqV[i].first);
        }

        return result;
    }
};




// runtime - 2ms
class Solution {
public:
    typedef pair<int,int> p;
    vector<int> topKFrequent(vector<int>& nums, int k) {
        int n = nums.size();
        unordered_map<int,int> mp;
        for(int &num : nums) {
            mp[num]++;
        }
        // define min heap
        priority_queue<p, vector<p>, greater<p>> pq; // min - heap

       // step 3 // push elements into the main heap
        for (auto &it : mp) // traverse the mapo to push into the quqeue
        {
            int value = it.first;
            int freq = it.second;

            pq.push({freq,value}); // queue is reordered on the //basius of the frequency
            if(pq.size() > k) {
                pq.pop();
            }
            
        }

        // step 4 result
        vector<int> ans;
        while( !pq.empty()) {
            ans.push_back(pq.top().second);
            pq.pop();
        }
        return ans;
    


    }
};