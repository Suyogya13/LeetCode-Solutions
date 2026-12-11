class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        ArrayList<Integer> l = new ArrayList<>();
        boolean[] visited = new boolean[m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(nums1[i] == nums2[j] && !visited[j]) {
                    l.add(nums2[j]);
                    visited[j] = true;
                    break;
                }
            }
        }
        int[] ans = new int[l.size()];
        for(int i = 0; i < l.size(); i++) {
            ans[i] = l.get(i);
        }
        return ans;
    }
}