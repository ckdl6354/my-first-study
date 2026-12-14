//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/120813
class Solution {
    public int[] solution(int n) {
        int [] odd = new int [(n+1)/2];
        int index =0; //배열의 번호를 가르킬 변수
        for(int i=0;i<=n;i++){
            if(i %2 != 0) {
                odd[index] = i; //index에 홀 수 저장
                index++; //index의 숫자 1 증가
            }  
        }
        return odd;
    }
}
// 응용 문제: n 이하의 3의 배수 오름차순 반환
class Solution {
    public int[] solution(int n) {
        int[] num = new int[n / 3];
        int index = 0;
        for (int i = 3; i <= n; i += 3) {
            num[index++] = i; // num[index]에 i를 먼저 넣은 뒤, index를 1 증가시킴
        }
        return num;
    }
}
