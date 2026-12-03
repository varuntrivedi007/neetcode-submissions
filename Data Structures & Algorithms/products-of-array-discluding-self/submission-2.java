class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;
        int[] r = new int[n];

        int prefix = 1;
        for(int i = 0; i < n ; i++){
            r[i] = prefix;
            prefix = prefix * nums[i];
        }

        int suffix = 1;

        for(int i = n-1; i>=0; i--){
            r[i] = r[i] * suffix;
            suffix = suffix * nums[i];
        }

        return r;
    }
}  
