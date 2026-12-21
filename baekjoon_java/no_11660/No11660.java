package no_11660;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
/*
문제: 백준 11660번 - 구간 합 구하기 5

로직
- 표를 입력받으면서 (1, 1)부터 각 칸까지의 2차원 누적합을 만든다.
- 각 쿼리에서 오른쪽 아래 칸까지의 누적합을 기준으로 구간 합을 계산한다.
- 쿼리 결과를 StringBuilder에 모아 한 번에 출력한다.

핵심 구현
- 현재 칸의 값에 위쪽과 왼쪽 누적합을 더하고, 두 영역이 겹치는 왼쪽 위 누적합을 한 번 뺀다.
- 구간 합은 prefix[x2][y2]에서 위쪽과 왼쪽 영역을 빼고, 두 번 빠진 왼쪽 위 영역을 다시 더한다.

포인트
- x는 행, y는 열을 의미한다.
- 누적합 배열을 (N + 1) × (N + 1) 크기로 만들고 0행과 0열을 0으로 둔다.
- 누적합을 만드는 데 O(N²), 쿼리 하나를 처리하는 데 O(1)이 걸린다.

회고
- 누적합을 만들 때는 겹친 영역을 빼고, 구간 합을 구할 때는 두 번 뺀 영역을 다시 더한다는 점이 핵심이었다.
*/
public class No11660 {
    public class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[][] prefix = new int[n + 1][n + 1];

            for (int row = 1; row <= n; row++) {
                st = new StringTokenizer(br.readLine());

                for (int col = 1; col <= n; col++) {
                    int value = Integer.parseInt(st.nextToken());

                    prefix[row][col] = value
                            + prefix[row - 1][col]
                            + prefix[row][col - 1]
                            - prefix[row - 1][col - 1];
                }
            }

            StringBuilder answer = new StringBuilder();

            for (int query = 0; query < m; query++) {
                st = new StringTokenizer(br.readLine());

                int x1 = Integer.parseInt(st.nextToken());
                int y1 = Integer.parseInt(st.nextToken());
                int x2 = Integer.parseInt(st.nextToken());
                int y2 = Integer.parseInt(st.nextToken());

                int sum = prefix[x2][y2]
                        - prefix[x1 - 1][y2]
                        - prefix[x2][y1 - 1]
                        + prefix[x1 - 1][y1 - 1];

                answer.append(sum).append('\n');
            }

            System.out.print(answer);
        }
    }
}
