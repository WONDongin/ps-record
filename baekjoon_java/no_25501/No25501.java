package no_25501;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/*
문제: 재귀의 귀재

로직
- 문자열의 양 끝 문자를 비교한다.
- 두 문자가 같으면 왼쪽 인덱스는 1 증가시키고 오른쪽 인덱스는 1 감소시켜 재귀 호출한다.
- 두 문자가 다르면 0, 두 인덱스가 만나거나 교차하면 1을 반환한다.

핵심 구현
- recursion 함수에 진입할 때마다 callCount를 1 증가시킨다.
- 테스트케이스마다 callCount를 0으로 초기화한다.
- 판별 결과와 호출 횟수를 공백으로 구분해 출력한다.

포인트
- 첫 호출과 종료 조건을 확인하는 마지막 호출도 횟수에 포함한다.
- 길이가 1인 문자열은 첫 호출에서 종료되므로 1 1을 출력한다.

회고
- 비교 횟수와 호출 횟수가 달라질 수 있어 함수 진입 시점에 카운터를 증가시켰다.
*/
public class No25501 {
    public class Main {
        private static int callCount;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int testCases = Integer.parseInt(br.readLine());
            StringBuilder output = new StringBuilder();

            for (int i = 0; i < testCases; i++) {
                String s = br.readLine();

                // 테스트케이스마다 호출 횟수 초기화
                callCount = 0;
                int result = recursion(s, 0, s.length() - 1);

                output.append(result).append(' ')
                        .append(callCount).append('\n');
            }

            System.out.print(output);
        }

        private static int recursion(String s, int left, int right) {
            // 종료 조건에 걸리는 호출도 포함
            callCount++;

            if (left >= right) {
                return 1;
            }

            if (s.charAt(left) != s.charAt(right)) {
                return 0;
            }

            return recursion(s, left + 1, right - 1);
        }
    }
}
