class Solution {
    public int solution(int a, int b) {
        
        String sa = String.valueOf(a);
        String sb = String.valueOf(b);
        Integer ab = Integer.parseInt(sa + sb);
        Integer ba = Integer.parseInt(sb + sa);
        
        int answer = ab > ba ? ab : ba;
        
        return answer;
    }
}