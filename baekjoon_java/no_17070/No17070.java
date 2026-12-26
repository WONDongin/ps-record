package no_17070;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
문제: 백준 17070번 - 파이프 옮기기 1

로직
- 파이프 끝점의 좌표와 방향별로 해당 상태에 도달하는 방법의 수를 저장한다.
- (1, 2)에 가로 방향으로 놓인 초기 상태를 1로 설정한다.
- 격자를 순회하며 이동 가능한 다음 상태에 현재 상태의 경우의 수를 더한다.
- (N, N)에 도달한 가로·세로·대각선 상태의 경우의 수를 합산한다.

핵심 구현
- 오른쪽으로 이동할 때는 현재 칸의 가로·대각선 상태를 더한다.
- 아래로 이동할 때는 현재 칸의 세로·대각선 상태를 더한다.
- 오른쪽 아래로 이동할 때는 세 방향의 상태를 모두 더한다.

포인트
- 대각선 이동은 오른쪽, 아래, 오른쪽 아래 칸이 모두 비어 있어야 한다.
- 같은 좌표에 도착해도 파이프 방향에 따라 다음 이동이 달라지므로 방향별로 관리한다.
- 이동할 때마다 행이나 열 번호가 증가하므로 위에서 아래로, 왼쪽에서 오른쪽으로 순회한다.

회고
- 좌표와 방향을 함께 DP 상태로 두니, 같은 상태에 도달한 여러 경로를 합쳐 계산할 수 있었다.
*/
public class No17070 {
    public class Main {
        private static final int HORIZONTAL = 0;
        private static final int VERTICAL = 1;
        private static final int DIAGONAL = 2;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());

            int[][] board = new int[n + 1][n + 1];

            for (int row = 1; row <= n; row++) {
                StringTokenizer st = new StringTokenizer(br.readLine());

                for (int col = 1; col <= n; col++) {
                    board[row][col] = Integer.parseInt(st.nextToken());
                }
            }

            int[][][] dp = new int[n + 1][n + 1][3];
            dp[1][2][HORIZONTAL] = 1;

            for (int row = 1; row <= n; row++) {
                for (int col = 2; col <= n; col++) {
                    int horizontal = dp[row][col][HORIZONTAL];
                    int vertical = dp[row][col][VERTICAL];
                    int diagonal = dp[row][col][DIAGONAL];

                    if (col < n && board[row][col + 1] == 0) {
                        dp[row][col + 1][HORIZONTAL] += horizontal + diagonal;
                    }

                    if (row < n && board[row + 1][col] == 0) {
                        dp[row + 1][col][VERTICAL] += vertical + diagonal;
                    }

                    if (row < n && col < n
                            && board[row][col + 1] == 0
                            && board[row + 1][col] == 0
                            && board[row + 1][col + 1] == 0) {
                        dp[row + 1][col + 1][DIAGONAL] += horizontal + vertical + diagonal;
                    }
                }
            }

            int answer = dp[n][n][HORIZONTAL]
                    + dp[n][n][VERTICAL]
                    + dp[n][n][DIAGONAL];

            System.out.println(answer);
        }
    }
}
