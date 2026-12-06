//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/181849
class Solution {
    public int solution(String num_str) {
         int answer = 0;
        for(int i =0;i<num_str.length();i++){
         answer += num_str.charAt(i)-'0';
            
        }
        return answer;
    }
}
//문제 추가 풀이
class Solution {
    public int solution(String num_str) {
        int answer = 0;
        for(int i=0;i<num_str.length();i++){
            if(num_str.charAt(i) % 2 == 0 ){ 
                answer+=num_str.charAt(i)-'0'; // 문자 '5' => 숫자 5로 변환후 더하기
            }
        }
        return answer;
    }
}
