package no_9465;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 스티커

로직
- 왼쪽 열부터 오른쪽으로 이동하면서 스티커 점수의 최댓값을 구한다.
- 각 열을 아무것도 안 고른 경우, 위쪽을 고른 경우, 아래쪽을 고른 경우로 나눈다.
- 마지막 열에서 세 상태 중 가장 큰 값을 출력한다.

핵심 구현
- 현재 열의 위쪽을 고르면 이전 열에서 아무것도 안 골랐거나 아래쪽을 고른 경우만 이어 붙인다.
- 현재 열의 아래쪽을 고를 때도 같은 방식으로 이전 열의 상태를 확인한다.
- 현재 열의 세 값을 모두 계산한 뒤 이전 상태를 갱신한다.

포인트
- 열을 통째로 건너뛸 수 있으므로 아무것도 안 고른 경우도 저장한다.
- 다음 열을 계산할 때는 바로 이전 열의 상태만 필요하다.

회고
- 현재 열에서 뭘 골랐는지 세 가지로 나누니, 인접 조건을 점화식으로 옮기기 쉬웠다.
*/
public class No9465 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int testCases = Integer.parseInt(reader.readLine());
            StringBuilder answer = new StringBuilder();

            for (int testCase = 0; testCase < testCases; testCase++) {
                int columnCount = Integer.parseInt(reader.readLine());

                // 위쪽 점수가 먼저 들어오니까 배열에 담아둠
                int[] topScore = new int[columnCount];
                StringTokenizer tokenizer = new StringTokenizer(reader.readLine());

                for (int column = 0; column < columnCount; column++) {
                    topScore[column] = Integer.parseInt(tokenizer.nextToken());
                }

                tokenizer = new StringTokenizer(reader.readLine());

                // 이전 열 기준으로 안 고름 / 위쪽 고름 / 아래쪽 고름
                // 첫 열 앞에는 스티커가 없으니까 전부 0에서 시작
                int previousNone = 0;
                int previousTop = 0;
                int previousBottom = 0;

                for (int column = 0; column < columnCount; column++) {
                    int bottomScore = Integer.parseInt(tokenizer.nextToken());

                    // 이번 열을 건너뛰면 이전에 뭘 골랐든 상관없음
                    int currentNone = Math.max(previousNone, Math.max(previousTop, previousBottom));

                    // 왼쪽 같은 줄은 붙어 있음. 왼쪽 열을 비웠거나 대각선이면 가능
                    int currentTop = Math.max(previousNone, previousBottom) + topScore[column];
                    int currentBottom = Math.max(previousNone, previousTop) + bottomScore;

                    // 이전 값이 계산 중에 섞이지 않게 세 값 다 구한 뒤 덮어씀
                    previousNone = currentNone;
                    previousTop = currentTop;
                    previousBottom = currentBottom;
                }

                // 마지막 열도 건너뛸 수 있으니까 세 값 전부 비교
                int maxScore = Math.max(previousNone, Math.max(previousTop, previousBottom));
                answer.append(maxScore).append('\n');
            }

            System.out.print(answer);
        }
    }
}
