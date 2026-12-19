/*
Given a string s and an array of strings words, determine whether s is a prefix string of words.

A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.

Return true if s is a prefix string of words, or false otherwise.

 

Example 1:

Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.
*/

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        int n=s.length();
        for(String word:words) {
            for(int j=0; j<word.length(); j++) {
                if(i<n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does
                    return false;
                }
            }
            if(i==n) {
                // the prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}


class Solution
{
	public boolean isPrefixString(String s, String[] words)
	{
		int idx=0;
		for(String word:words) {
			if(!s.startsWith(word, idx))
				return false;
			idx += word.length();
			if(idx == s.length())
				return true;
		}
		return false;
	}
}