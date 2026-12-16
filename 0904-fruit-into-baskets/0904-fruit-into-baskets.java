class Solution {
    public int totalFruit(int[] fruits) {
        HashSet<Integer> set = new HashSet<>();
        int[] count = new int[fruits.length];
        int start=0;
        int max=0;
        for (int i=0;i<fruits.length;i++) {
            set.add(fruits[i]);
            count[fruits[i]]++;
            while (set.size()>2){
                count[fruits[start]]--;
                 
                if (count[fruits[start]] == 0) {
                    set.remove(fruits[start]);
                }
                 start++;
               
            }
            max = Math.max(max, i - start + 1);
        }
        return max;
    }
}
