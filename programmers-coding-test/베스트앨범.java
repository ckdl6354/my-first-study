// 문제 출처: https://school.programmers.co.kr/learn/courses/30/lessons/42579?language=java
import java.util.*; // Map, HashMap, List, ArrayList 등 유틸리티 클래스 임포트

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        int[] answer = {}; // 최종 정답(노래 고유 번호 배열)을 담을 변수 선언

        // 1. 장르별 총 재생 횟수 및 장르별 노래(인덱스) 목록 저장
        Map<String, Integer> genreTotal = new HashMap<>(); // Key: 장르명, Value: 해당 장르의 총 재생 횟수
        Map<String, List<Integer>> genreSongs = new HashMap<>(); // Key: 장르명, Value: 해당 장르에 속한 노래들의 고유 번호(인덱스) 리스트

        // 모든 노래를 순회하며 두 개의 Map에 데이터 누적
        for (int i = 0; i < genres.length; i++) {
            // 기존 장르의 누적 재생 횟수를 가져오고(없으면 0), 현재 노래의 재생 횟수(plays[i])를 더해 업데이트
            genreTotal.put(genres[i], genreTotal.getOrDefault(genres[i], 0) + plays[i]);
            
            // 해당 장르가 genreSongs에 아직 등록되지 않았다면 새로운 빈 ArrayList를 생성해 삽입
            genreSongs.putIfAbsent(genres[i], new ArrayList<>());
            
            // 해당 장르의 노래 리스트에 현재 노래의 고유 번호(i)를 추가
            genreSongs.get(genres[i]).add(i);
        }

        // 2. 총 재생 횟수가 많은 장르 순으로 정렬
        List<String> sortedGenres = new ArrayList<>(genreTotal.keySet()); // Map의 Key(장르명)들만 모아 정렬 가능한 List로 변환
        sortedGenres.sort((a, b) -> genreTotal.get(b) - genreTotal.get(a)); // 장르별 총 재생 횟수를 기준으로 내림차순(큰 순서대로) 정렬

        // 3. 장르 내에서 조건에 맞게 정렬 후 최대 2곡 선택
        List<Integer> resultList = new ArrayList<>(); // 베스트 앨범에 수록될 노래의 고유 번호를 순서대로 임시 저장할 리스트
        
        // 총 재생 횟수가 가장 많은 장르부터 하나씩 꺼내어 반복
        for (String genre : sortedGenres) {
            List<Integer> songs = genreSongs.get(genre); // 현재 장르에 속한 노래 고유 번호 리스트 가져오기
            
            // 장르 내 노래들을 문제의 우선순위 조건에 맞게 정렬
            songs.sort((a, b) -> {
                if (plays[a] != plays[b]) { // 두 노래의 재생 횟수가 다르다면
                    return plays[b] - plays[a]; // 재생 횟수 기준 내림차순 정렬 (많이 재생된 곡이 앞으로)
                }
                return a - b; // 재생 횟수가 같다면 고유 번호(인덱스) 기준 오름차순 정렬 (번호가 낮은 곡이 앞으로)
            });

            // 정렬된 리스트에서 가장 많이 재생된 첫 번째 곡(0번 인덱스)을 결과 리스트에 추가 (장르에 최소 1곡은 존재하므로 안전)
            resultList.add(songs.get(0));
            
            // 해당 장르에 곡이 2개 이상 있다면 두 번째 곡(1번 인덱스)까지 결과 리스트에 추가
            if (songs.size() > 1) {
                resultList.add(songs.get(1));
            }
        }
        // 4. answer 배열에 결과 담기
        answer = new int[resultList.size()]; // 최종 선택된 노래 개수만큼의 크기로 int 배열 초기화
        
        // ArrayList(Integer)에 담긴 고유 번호들을 기본형 int 배열(answer)로 하나씩 복사
        for (int i = 0; i < resultList.size(); i++) {
            answer[i] = resultList.get(i);
        }

        return answer; // 완성된 베스트 앨범 수록곡 배열 반환
    }
}
