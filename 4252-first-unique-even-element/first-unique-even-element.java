class Solution {
    public int firstUniqueEven(int[] nums) {
        LinkedHashMap <Integer,Integer >hm=new LinkedHashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);

            }
        }
        int x=-1;
        for(int i:hm.keySet())
        {
            if(hm.get(i)==1)
            {
                x=i;
                break;
            }
        }
        return x;
    }
}