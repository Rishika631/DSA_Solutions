class Solution {
    public void reverse(int i, int j, int[] nums)
    {
        while(i<j)
        {
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {
        if(nums.length<=1) return;
        int n=nums.length;
        k=k%n;
        reverse(0, n-1, nums);
        reverse(0,k-1, nums);
        reverse(k, n-1, nums);
    }
}
//TC-O(n) as n/2 for first 2 halfs and n/2 for last as half mai aate hi swap ruk jayega o total nums
//SC-O(1)

// class Solution {
//     public void reverse(int i, int j, int[] nums)
//     {
//         while(i<j)
//         {
//             int temp=nums[i];
//             nums[i]=nums[j];
//             nums[j]=temp;
//             i++;
//             j--;
//         }
//     }
//     public void rotate(int[] nums, int k) {
//         if(nums.length<=1) return;
//         int n=nums.length;
//         k=k%n;
//         k=n-k;
//         reverse(0,k-1, nums);
//         reverse(k, n-1, nums);
//         reverse(0, n-1, nums);
//     }
// }
// //TC-O(n) as n/2 for first 2 halfs and n/2 for last as half mai aate hi swap ruk jayega o total nums
// //SC-O(1)