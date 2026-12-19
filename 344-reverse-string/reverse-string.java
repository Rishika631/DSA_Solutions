// class Solution {
//     public void reverseString(char[] s) {
//         int n=s.length;
//         for(int i=0;i<n/2;i++)
//         {
//             char temp=s[i];
//             s[i]=s[n-i-1];
//             s[n-i-1]=temp;
//         }
//     }
// }
//TC->n
//SC->const(o(1))

//using recursion
class Solution {
    public void recursivefn(int i,char[] s, int n){
        if(i>=n/2)
        return;
        char temp=s[n-i-1];
        s[n-i-1]=s[i];
        s[i] =temp;
        recursivefn(i+1, s, n);
    }

    public void reverseString(char[] s) {
        int n=s.length;
        recursivefn(0, s, n);
    }
}
//TC-O(n) that is n is length of string 
//SC-O(n) it will have at max n/2 calls in stack 