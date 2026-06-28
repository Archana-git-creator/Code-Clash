import java.util.*;
class Solution2{
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer, Integer> map = new HashMap<>();
       for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
       PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> map.get(b) - map.get(a)
        );

       
        pq.addAll(map.keySet());

        
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }

public static void main(String[] args){
    Solution2 s=new Solution2();
    int[] nums={1,1,1,2,2,3};
    int k=2;
    int[] ans=s.topKFrequent(nums,k);
    System.out.println("Top" +k+ "Frequent Elements:");
    for(int i=0;i<ans.length;i++){
        System.out.print(ans[i]+" ");
    }
}
}