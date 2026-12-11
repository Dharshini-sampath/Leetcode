class Solution {
    public boolean isAnagram(String s, String t) {
        char[] chars=s.toCharArray();
        char[] c=t.toCharArray();
        Arrays.sort(chars);
        Arrays.sort(c);
        String sorted=new String(chars);
        String sort1=new String(c);
       return sorted.equals(sort1);
}
    }
     