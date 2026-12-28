class Solution {
    public boolean hasDuplicate(int[] nums) {
    
    Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) return true; // add returns false if already present
        }
        return false;
}
}
