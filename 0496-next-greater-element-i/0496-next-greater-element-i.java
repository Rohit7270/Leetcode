class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] arr = new int[n];
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: nums2){
            while(!st.isEmpty() && st.peek() <= num){
                map.put(st.pop(), num);
            }
            st.push(num);
        }
        for(int i = 0; i< nums1.length; i++){
            arr[i] = map.getOrDefault(nums1[i], -1);
        }
        return arr;
    }
}