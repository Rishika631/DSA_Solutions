// class Solution {
//     public String frequencySort(String s) {
//         // 1st approach
//         //1. hashmap and get char int freq
//         //2. priority queue with descending freq and alphabatical order
//         //3. add hashmap in priority queue 
//         //4. poll priority queue and append in string

//         HashMap<Character, Integer> freq=new HashMap<>();
//         for(int i=0;i<s.length();i++)
//         {
//             freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i),0)+1);
//         }
//         PriorityQueue<Map.Entry<Character,Integer>> pq=new PriorityQueue<>(// Map.entry is one key value pair in map and map<> is whole hashmap in each node of heap
//             (a,b)-> {
//                 if(!(a.getValue().equals(b.getValue())))
//                 {
//                    return b.getValue()-a.getValue();//final num positive then b pehle in ordering else if final num negative then a pehle
//                    //eg a->2 and b->1 then a-b->2-1=1 positive means b pehle so it is 1,2 so asending order we want descending so ulta we will do
//                 }
//                 else
//                 {
//                     return a.getKey()-b.getKey();// alphabetical order so a suppose 97 and b 98 then a-b is 97-98 is -1 so negative so a pehle so a,b which is alphabetical
//                 }
//             }
//         );
//         pq.addAll(freq.entrySet());
//         StringBuilder ans=new StringBuilder();
//         while(!pq.isEmpty())
//         {
//             Map.Entry<Character,Integer> entry=pq.poll();
//             ans.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));//char get then .repeat just gievs new string repeated that many times so if s.repeat(3) and s is a then it will give aaa
//         }
//         return ans.toString();// as string builder
//     }
// }
//Sc-o(k+n) as priorituy queue stores k nodes with char and freq and n as string builder ans 
//TC-O(n+ klogk) each poll and add takes logk at worst as height of heap from bottom to top/ top to bottom and we have k ele so k times same as we are adding or removing k elements and each time logk so klogk--> k is distinct char elements
// and n for Counting the characters: O(n) hashmap count so str loop and Building the output with repeat and append: O(n)

//2nd approach
class Solution {
    public String frequencySort(String s) {
        // 2nd approach
        //1. hashmap and get char int freq
        //2. Treemap with freq as key and char list as value
        //3. add list in treemap 
        //4. loop through treemap and get each ele sort list and then add in string

        HashMap<Character, Integer> freq=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i),0)+1);
        }
        TreeMap<Integer,List<Character>> tm=new TreeMap<>(Collections.reverseOrder());// integer first so descending order opf freq mai sort ho as collections.reverseorder
        for(Map.Entry<Character,Integer> entry: freq.entrySet())
        {

            if(!tm.containsKey(entry.getValue()))
            {
                tm.put(entry.getValue(),new ArrayList<>());; 
            }
            tm.get(entry.getValue()).add(entry.getKey());
            // if(tm.containsKey(entry.getValue()))
            // {
            //     tm.get(entry.getValue()).add(entry.getKey()); // this will add the char of that freq in the list of that freq in tree map
            // }
            // else
            // {
            //     ArrayList<Character> n=new ArrayList<>();
            //     n.add(entry.getKey());
            //     tm.put(entry.getValue(),n);
            // }
        }

        StringBuilder ans=new StringBuilder();

        for(Map.Entry<Integer,List<Character>> entry: tm.entrySet())
        {
            int frequency=entry.getKey();
            List<Character> chars=entry.getValue();
            Collections.sort(chars); //asending order sort of char list
            for(char ch:chars)
            {
                for(int i=0;i<frequency;i++)
                {
                    ans.append(ch);
                }
            }
        }

        return ans.toString();// as string builder
    }
}
// TC: O(n + k log k)
//     n = length of s, k = distinct characters, f = distinct frequencies (f ≤ k)
//     n for counting and building output; k log k for TreeMap inserts and sorting the lists
// SC: O(n) including the output string, O(k) auxiliary (HashMap + TreeMap with f keys and k chars in lists)