class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        fun(nums, 0, temp, visited, l);
        return l;
    }
    void fun(int[] nums, int i, List<Integer> temp, boolean[] visited, List<List<Integer>> l) {
        if (i == nums.length) {
            l.add(new ArrayList<>(temp));
            return;
        }
        for (int j = 0; j < nums.length; j++) {
            if (!visited[j]) {
                temp.add(nums[j]);
                visited[j] = true;
                fun(nums, i + 1, temp, visited, l);
                temp.remove(temp.size() - 1);
                visited[j] = false;
            }
        }
    }
}
