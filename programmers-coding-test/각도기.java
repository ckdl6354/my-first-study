//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/120829
class Solution {
    public int solution(int angle) {
        int quotient = angle/90;
        switch(quotient){
            case 0: return 1;
            case 1: if(angle%90==0){return 2;}else{return 3;}
            case 2: return 4;
            default: return 0;
        }
    }
}
// [연습 문제] 게임 경험치(EXP) 상태 판별
// • 0 초과 100 미만 : 1 (1레벨 수련 중)
// • 정확히 100 : 2 (1레벨 달성)
// • 100 초과 200 미만 : 3 (2레벨 수련 중)
// • 정확히 200 : 4 (2레벨 달성)
// • 200 초과 300 미만 : 5 (3레벨 수련 중)
// • 정확히 300 : 6 (최고 레벨 달성)

class Solution {
    public int solution(int exp) {
        if (exp < 100) {
            return 1;
        } else if (exp == 100) {
            return 2;
        } else if (exp < 200) {
            return 3;
        } else if (exp == 200) {
            return 4;
        } else if (exp < 300) {
            return 5;
        } else {
            return 6;
        }
    }
}
