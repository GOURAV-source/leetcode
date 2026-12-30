class Solution {
    public String kthDistinct(String[] arr, int k) {
        for (String s : arr) {
            int count = 0;
            for (String t : arr)
                if (s.equals(t)) count++;
            if (count == 1 && --k == 0)
                return s;
        }
        return "";
    }
}