class Solution {
    public String kthDistinct(String[] arr, int k) {
        /*
        - arr.len -> 1000
        - arr[i].len -> 5
        - need to access prev values
        Time - O(n)
        Space - O(n)
        */

        Map<String, Integer> arrMap = new HashMap<>();

        for(String arrVal:arr){
            arrMap.put(arrVal, arrMap.getOrDefault(arrVal, 0)+1);
        }

        for(String arrVal:arr) {
            if(arrMap.get(arrVal) == 1) k--;
            if(k == 0) return arrVal;
        }

        return "";
    }
}