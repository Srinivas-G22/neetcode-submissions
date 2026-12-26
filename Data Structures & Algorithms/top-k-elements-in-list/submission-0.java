class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int n : nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> b[1]-a[1]);
        for(int num : map.keySet()){
            heap.offer(new int[]{num,map.get(num)});
        }
        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i] = heap.remove()[0];
        }
        return result;
    }
}
