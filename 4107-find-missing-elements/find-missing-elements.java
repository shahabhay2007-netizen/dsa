class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int max=0;
        int min=99999;
        ArrayList<Integer>al=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(min>nums[i])
            {
                min=nums[i];
            }
            if(max<nums[i])
            {
                max=nums[i];
            }
        }
        int flag=0;
        while(min<max)
        {
            min=min+1;
            flag=0;
            for(int i=0;i<nums.length;i++)
            {
                if(min==nums[i])
                {
                    flag=1;
                }
            }
            if(flag==0)
            {
             al.add(min);
            }

        }
       return al;

    }
}