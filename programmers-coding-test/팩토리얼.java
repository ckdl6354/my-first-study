//문제출처: https://school.programmers.co.kr/learn/courses/30/lessons/120848

class Solution {
    public int solution(int n) {
        int answer = 1; // 곱할 숫자
        int fact = 1;   // 팩토리얼 계산 결과 값을 누적할 변수
        
        // 팩토리얼 결과(fact)가 n 이하일 때까지 반복
        while (fact <= n) {
            answer++;             // 다음 숫자로 증가 (2, 3, 4...)
            fact = fact * answer; // 증가한 숫자를 기존 팩토리얼 값에 누적
        }
        
        return answer - 1;
    }
}

//같은 문제(1) 다시풀어보기
class Solution {
    public int solution(int n) {
        int i = 0;       // 지수 (0부터 시작, 기존 코드의 answer 역할)
        int power = 1;   // 2의 거듭제곱 누적 값 (2^0 = 1부터 시작, 기존 코드의 fact 역할)
        
        while(power <= n){
            i++;
            power = power * 2;
        }
        return i - 1;
    }
}

//같은 문제(2) 다시풀어보기
class Solution {
    public int solution(int n) {
        int count = 1; // 더한 홀수의 개수
        int odd = 1;   // 현재 더할 홀수 
        int sum = 1;   // 홀수들의 누적 합
        
        while (sum <= n) {
            count++;
            odd = odd + 2;   // 다음 홀수로 증가시킴(2씩 증가)
            sum = sum + odd;
        } 
        return count - 1;
    }
}
