//문제출처:https://school.programmers.co.kr/learn/courses/30/lessons/42579?language=java
import java.util.*;
class Solution {
    public int[] solution(String[] genres, int[] plays) {
        int[] answer = {};
        
        // 1. 장르별 총 재생 횟수 및 장르별 노래(인덱스) 목록 저장
        Map<String, Integer> genreTotal = new HashMap<>();
        Map<String, List<Integer>> genreSongs = new HashMap<>();
        
        for (int i = 0; i < genres.length; i++) {
            genreTotal.put(genres[i], genreTotal.getOrDefault(genres[i], 0) + plays[i]);
            genreSongs.putIfAbsent(genres[i], new ArrayList<>());
            genreSongs.get(genres[i]).add(i);
        }
        
        // 2. 총 재생 횟수가 많은 장르 순으로 정렬
        List<String> sortedGenres = new ArrayList<>(genreTotal.keySet());
        sortedGenres.sort((a, b) -> genreTotal.get(b) - genreTotal.get(a));
        
        // 3. 장르 내에서 조건에 맞게 정렬 후 최대 2곡 선택
        List<Integer> resultList = new ArrayList<>();
        for (String genre : sortedGenres) {
            List<Integer> songs = genreSongs.get(genre);
            songs.sort((a, b) -> {
                if (plays[a] != plays[b]) {
                    return plays[b] - plays[a]; // 재생 횟수 내림차순
                }
                return a - b; // 재생 횟수 같으면 고유 번호 오름차순
            });   
            resultList.add(songs.get(0));
            if (songs.size() > 1) {
                resultList.add(songs.get(1));
            }
        }
        // 4. answer 배열에 결과 담기
        answer = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            answer[i] = resultList.get(i);
        }        
        return answer;
    }
}
