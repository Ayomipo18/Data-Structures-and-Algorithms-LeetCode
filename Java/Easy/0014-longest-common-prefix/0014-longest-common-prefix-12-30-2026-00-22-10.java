class Solution {
    public String longestCommonPrefix(String[] strs) {
        /*
        - Time O(n) - where n is the total length of the entire char in the array
        - Space - O(m) - length of first string
        - input strs length -> 200
        - strs[i] length -> 200
        - so basically array of strings of len 200, and each str can also be len 200
        - longest common prefix
        - go through the strs and get a prefix, then that prefix should exist in other strings
        - i am thinking to have an initial prefix, which is the initial string, then we iterate through the arr strs and we cancel out chars that don't match, then we update the next prefix and pass it on to the next
        - then we see what is left at the end of day
        */

        StringBuilder commonPrefix = new StringBuilder(strs[0]);

        for(String str_val : strs) {
            int cPrefixIdx = 0;
            int str_valIdx = 0;
            StringBuilder newCommonPrefix = new StringBuilder();

            while(cPrefixIdx < commonPrefix.length() && str_valIdx < str_val.length() &&  commonPrefix.charAt(cPrefixIdx) == str_val.charAt(str_valIdx)) {
                newCommonPrefix.append(str_val.charAt(str_valIdx));
                //check for empty commonprefix
                cPrefixIdx++;
                str_valIdx++;
            }

            commonPrefix = new StringBuilder(newCommonPrefix.toString());

        }

        return commonPrefix.toString();

    }
}