class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(candidates);
        fun(candidates, 0, 0, target, temp, l);
        return l;
    }
    void fun(int[] arr, int i, int sum, int target, List<Integer> temp, List<List<Integer>> l) {
        if (sum == target) {
            l.add(new ArrayList<>(temp));
            return;
        }
        if (i >= arr.length || sum > target) {
            return;
        }
        temp.add(arr[i]);
        fun(arr, i + 1, sum + arr[i], target, temp, l);
        temp.remove(temp.size() - 1);
        int next = i + 1;
        while (next < arr.length && arr[next] == arr[i]) {
            next++;
        }
        fun(arr, next, sum, target, temp, l);
    }
}
