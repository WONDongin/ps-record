package no_1340;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
/*
문제: 연도 진행바

로직
- 입력 문자열에서 월, 일, 연도, 시간, 분 분리
- HashMap을 활용하여 영어 월을 배열 인덱스로 변환
- 윤년 여부를 확인하여 2월의 일수 변경
- 현재 날짜까지 경과한 시간을 분 단위로 변환
- 해당 연도의 전체 시간 대비 경과 시간의 비율 계산

핵심 구현
- replace()를 활용하여 입력 문자열의 쉼표 제거
- StringTokenizer와 split()을 활용한 날짜 및 시간 파싱
- HashMap과 배열을 활용한 월별 일수 관리
- 윤년 조건에 따라 365일 또는 366일 적용
- double 형변환을 통해 정수 나눗셈 방지

포인트
- 현재 날짜는 아직 하루가 지나지 않았으므로 day - 1 적용
- 400의 배수이거나 4의 배수이면서 100의 배수가 아닌 경우 윤년
- 일, 시간, 분을 모두 분 단위로 통일하여 계산

회고
- 문자열 파싱과 HashMap을 활용한 데이터 매핑 방식 복습
- 윤년 판별과 날짜 계산 로직 학습
- 시간 단위를 통일하여 진행률을 계산하는 방식 학습
*/
public class No1340 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String cleaned = br.readLine().replace(",", "");
        StringTokenizer st = new StringTokenizer(cleaned);

        String month = st.nextToken();
        int day = Integer.parseInt(st.nextToken());
        int year = Integer.parseInt(st.nextToken());

        String timeToken = st.nextToken();
        String[] timeParts = timeToken.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        Map<String, Integer> months = new HashMap<>();

        months.put("January", 0);
        months.put("February", 1);
        months.put("March", 2);
        months.put("April", 3);
        months.put("May", 4);
        months.put("June", 5);
        months.put("July", 6);
        months.put("August", 7);
        months.put("September", 8);
        months.put("October", 9);
        months.put("November", 10);
        months.put("December", 11);

        int[] days = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        if(year % 400 == 0 || year % 4 == 0 && year % 100 != 0){
            days[1] = 29;
        }

        // 현재 월 이전까지의 일수 계산
        int sum = 0;

        for (int i = 0; i < months.get(month); i++) {
            sum += days[i];
        }

        // 현재 월의 경과 일수 추가
        sum += day - 1;

        // 경과 시간 계산
        int elapsedMinutes = sum * 24 * 60 + hour * 60 + minute;

        // 해당 연도의 전체 시간 계산
        int totalDays = days[1] == 29 ? 366 : 365;
        int totalMinutes = totalDays * 24 * 60;

        // 연도 진행률 계산
        double present = (double) elapsedMinutes / totalMinutes * 100;

        System.out.println(present);
    }
}
