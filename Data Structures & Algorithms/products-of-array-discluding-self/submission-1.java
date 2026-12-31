class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];

        int prefixProd = 1;
        int suffixProd = 1;

        for(int i=0, j=nums.length-1; i<nums.length; i++, j--){
            prefix[i] = prefixProd;
            suffix[j] = suffixProd;
            prefixProd = prefixProd*nums[i];
            suffixProd = suffixProd*nums[j];
        }

        for(int i=0; i<nums.length; i++){
            nums[i] = prefix[i]*suffix[i];
        }
        
        return nums;
    }
}  
