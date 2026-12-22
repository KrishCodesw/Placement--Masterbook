class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));

        List<int[]> result=new ArrayList<>();
        int [] next = new int[2];
        int[] curr = intervals[0];

        for(int i=1; i<intervals.length;i++){
            next=intervals[i];
            if(curr[1]<next[0]){
                result.add(curr);
                curr=next;
            }else{
                curr[1] = Math.max(curr[1], next[1]);
            }
        }
        result.add(curr);
    return result.toArray(new int[result.size()][]);   
 }
}