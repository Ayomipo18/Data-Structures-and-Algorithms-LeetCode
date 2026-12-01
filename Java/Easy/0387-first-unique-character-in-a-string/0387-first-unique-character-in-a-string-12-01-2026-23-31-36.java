class Solution {
    public int firstUniqChar(String s) {
        int[] s_arr = new int[26];
        int p1 = 0;

        for(int p2=0; p2<s.length(); p2++) {
            int char_ascii = s.charAt(p2) - 'a';
            s_arr[char_ascii] += 1;
            while(p1 <= p2 && s_arr[s.charAt(p1) - 'a'] > 1) {
                p1 += 1;
            }
        }

        if(p1 >= s.length()) {
            return -1;
        }
        return p1; 
        /*
        - first non repeating char and return index
        - if it doesn't exist, return -1
        - p1 -> 0
        - p2 -> 0 -> 1 -> 2 -> till end

        - l
        - e -> repeated , ignore
        - t
        - c
        - o
        - d
        - e

        llol
        - p1 -> 0 -> 2
        - p2 -> 0 -> 1 (if char is repeated, move while loop, but this assumption is not right as it can also be this)

        - lalab
        - p1 -> 0 -> 1(we should do a while loop to move to the next index) -> 2(but this is already repeated) -> 3 -> 4
        - p2 -> 0 -> 1 -> 2 -> 3 -> 4

        - problems
        - i see a repetaed value, i move the next index (it wokrs atm)
        - But then i might move to a repeated value which was already discovered previoulsy
        - hpw about i just add a flag to it to say, this is also not valid

        return 0

        - p1 -> 0
        - p2 -> keeps moving, 
        - lowercase english alphabets
        - just 
        - two pointers while checking valid chars
        - valid here means 

        - loveleetcode
        - p1 -> 0 -> 1 -> 2
        - p2 -> 0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10

        - aabb
        - p1 -> 0 -> 1 -> 2 -> 3
        - p2 -> 0 -> 1 -> 2 -> 3

        return arr[index] is valid else return -1
        */
    }
}