class Solution {
    public String kthDistinct(String[] arr, int k) {
        /*
        - arr.len = 1000
        - arr[i] = 5
        - this problem wants me to preserve distinct but in order - hashmap can give distinct but then order
        - for order i need, stack - no(because when a val becomes not distinct, we won't be able to go back multiple times to pop it and then return all pop values into the stack), linkedlist - no, array solves my problem
        - use an hashmap to keep count of the vals, then if distinct(count = 1, reduce k)
        */

        Map<String, Integer> countMap = new HashMap<>();

        for(String val : arr) {
            countMap.put(val, countMap.getOrDefault(val, 0)+1);
        }

        for(String val : arr) {
            if(countMap.get(val) == 1) {
                k--;
                if (k==0) return val;
            }
        }

        return "";
    }
}