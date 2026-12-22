class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        int totalmask=1<<n;
        List<List<Integer>> answer=new ArrayList<>();
        for(int i=0;i<totalmask;i++)
        {
            List<Integer> current=new ArrayList<>();
            for(int j=0;j<n;j++)
            {
                if((i & (1<<j))!=0)
                {
                    current.add(nums[j]);
                }
            }
             answer.add(current);
        }
       return answer;
        
    }
}