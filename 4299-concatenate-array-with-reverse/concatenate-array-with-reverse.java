class Solution {
    public int[] concatWithReverse(int[] nums) {
        int nums1[]=new int[nums.length];
        int k=0;
        for(int i=nums.length-1;i>=0;i--)
        {
            nums1[k++]=nums[i];
        }
        int nums2[]=new int[2*nums.length];
        for(int i=0;i<nums.length;i++)
        {
            nums2[i]=nums[i];
        }
        int n=nums.length;
        for(int j=0;j<nums1.length;j++ )
        {
            nums2[n++]=nums1[j];
        }
        return nums2;

        
    }
}