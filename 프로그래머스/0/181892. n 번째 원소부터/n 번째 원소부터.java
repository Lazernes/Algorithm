class Solution {
    public int[] solution(int[] num_list, int n) {
        
        int a = num_list.length - n + 1;
        int index = 0;
        int[] answer = new int[a];
        
        for(int i=n-1; i<num_list.length; i++) {
            answer[index] = num_list[i];
            index++;
        }
        
        return answer;
    }
}