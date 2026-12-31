class Solution {
    public void swap(int i, int j, int[] nums)
    {
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public void moveZeroes(int[] nums) {
       int i=0;
       int j=i+1;
       while(j<nums.length)
       {
        while(i<nums.length && nums[i]!=0)
        {
            i++;
            j++;
        }
        if(j<nums.length && nums[j]!=0)
        {
            swap(i, j, nums);
            i++;
        }
        j++;
       }
    }
}
//TC-O(n) it touches or loop to each ele once
//SC-O(1)