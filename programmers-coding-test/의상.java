// 문제출처: https://school.programmers.co.kr/learn/courses/30/lessons/42578
import java.util.*;
class Solution {
    public int solution(String[][] clothes) {
        HashMap<String, Integer> list = new HashMap<>();
        int cnt = 1; // 전체 조합의 수를 누적해서 곱할 변수 선언
        for (int i = 0; i < clothes.length; i++) {
            list.put(clothes[i][1], list.getOrDefault(clothes[i][1], 0) + 1);
            // 맵에 이미 해당 종류가 있다면 기존 개수에 +1을 하고, 없다면 기본값 0에 +1을 하여 저장
        }
        for (String str : list.keySet()) {
            cnt *= list.get(str) + 1; // 해당 종류의 개수 +1을 cnt에 누적해서 곱함 (+1을 하는 이유는 아예 안 입는 경우까지 포함)
        }
        return cnt - 1;
        // 모든 종류의 의상을 하나도 입지 않은 경우 1가지 빼서 cnt 반환
    }
}
// 같은 풀이 다른 문제
import java.util.*;
class Solution {
    public int solution(String[][] ingredients) {
        HashMap<String,Integer> list = new HashMap<>();
        int cnt = 1;
        for(int i=0;i<ingredients.length;i++){
            list.put(ingredients[i][1],list.getOrDefault(ingredients[i][1],0)+1);
    }
        for(String str : list.keySet()){
            cnt *= list.get(str)+1;
        }
        return cnt -1;
    }
}
//     for (String[] item : ingredients) { //향상된 for문으로 사용할수있다.
//     list.put(item[1], list.getOrDefault(item[1], 0) + 1);
//}

//    for (int count : list.values()) { keySet()대신 values를 사용하면 list.get(str)을 생략
//    cnt *= (count + 1);
//}
