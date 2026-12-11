//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/120816
class Solution {
    public int solution(int slice, int n) {
        int pizzCnt = 1;
        while(pizzCnt*slice<n ){
            pizzCnt++;
            }
        return pizzCnt;
        }
    }
//같은 문제 다시 풀어보기
class Solution {
    public int solution(int n) {
        int pizzCnt = 1;
        while(pizzCnt * 6 % n != 0){ //피자 판 수 * 6을 사람수로 나눈 나머지가 n이 0이 아닐때까지 반복
            pizzCnt++;
        }
        return pizzCnt;
    }
}
