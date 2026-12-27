class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); 

        for (int num : nums) {
            List<List<Integer>> next = new ArrayList<>();

            for (List<Integer> list : result) {
                for (int i = 0; i <= list.size(); i++) {
                    List<Integer> copy = new ArrayList<>(list);
                    copy.add(i, num);
                    next.add(copy);
                }
            }

            result = next;
        }

        return result;
    }
}