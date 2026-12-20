package no_14502;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
/*
문제: 연구소

로직
- 빈 칸의 위치와 바이러스의 시작 위치를 저장한다.
- 빈 칸 중 3곳을 골라 벽을 세우고, 각 배치에서 BFS로 확산 범위를 구한다.
- 전체 빈 칸 수에서 새 벽 3개와 확산된 빈 칸 수를 빼 안전 영역의 최댓값을 갱신한다.

핵심 구현
- 백트래킹으로 벽을 세울 위치 3곳을 고른다.
- 모든 바이러스 시작점을 하나의 큐에 넣고 상하좌우로 BFS를 진행한다.
- BFS가 끝나면 직전에 세운 벽을 빈 칸으로 되돌린다.

포인트
- 다음 벽은 직전에 고른 빈 칸의 다음 인덱스부터 선택해 같은 배치의 중복 탐색을 막는다.
- 빈 칸을 큐에 넣는 순간 방문 처리해 여러 시작점에서 도달해도 한 번만 센다.
- BFS마다 방문 번호를 바꿔 방문 배열을 재사용한다.

회고
- 벽 배치와 확산 계산을 분리하니 각 배치에서 확인할 상태가 명확해졌다.
*/
public class No14502 {
    public class Main {
        private static final int[] DR = {-1, 1, 0, 0};
        private static final int[] DC = {0, 0, -1, 1};

        private static final List<Integer> emptyCells = new ArrayList<>();
        private static final List<Integer> virusCells = new ArrayList<>();

        private static int rows;
        private static int cols;
        private static int[][] board;
        private static int[][] visited;
        private static int[] queue;
        private static int simulationId;
        private static int maxSafeArea;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine());

            rows = Integer.parseInt(st.nextToken());
            cols = Integer.parseInt(st.nextToken());

            board = new int[rows][cols];
            visited = new int[rows][cols];
            queue = new int[rows * cols];

            for (int row = 0; row < rows; row++) {
                st = new StringTokenizer(br.readLine());

                for (int col = 0; col < cols; col++) {
                    int cell = Integer.parseInt(st.nextToken());
                    board[row][col] = cell;

                    int position = row * cols + col;
                    if (cell == 0) {
                        emptyCells.add(position);
                    } else if (cell == 2) {
                        virusCells.add(position);
                    }
                }
            }

            placeWalls(0, 0);
            System.out.println(maxSafeArea);
        }

        private static void placeWalls(int start, int count) {
            if (count == 3) {
                int safeArea = emptyCells.size() - 3 - countSpread();
                maxSafeArea = Math.max(maxSafeArea, safeArea);
                return;
            }

            // 남은 칸으로 벽 3개를 채울 수 있는 범위까지만 탐색
            int lastIndex = emptyCells.size() - (3 - count);

            for (int i = start; i <= lastIndex; i++) {
                int position = emptyCells.get(i);
                int row = position / cols;
                int col = position % cols;

                board[row][col] = 1;
                placeWalls(i + 1, count + 1);
                board[row][col] = 0;
            }
        }

        private static int countSpread() {
            // BFS마다 방문 번호를 바꿔 방문 배열 재사용
            simulationId++;
            int head = 0;
            int tail = 0;
            int spread = 0;

            for (int position : virusCells) {
                queue[tail++] = position;
            }

            while (head < tail) {
                int position = queue[head++];
                int row = position / cols;
                int col = position % cols;

                for (int dir = 0; dir < 4; dir++) {
                    int nextRow = row + DR[dir];
                    int nextCol = col + DC[dir];

                    if (nextRow < 0 || nextRow >= rows
                            || nextCol < 0 || nextCol >= cols) {
                        continue;
                    }

                    if (board[nextRow][nextCol] != 0
                            || visited[nextRow][nextCol] == simulationId) {
                        continue;
                    }

                    // 큐에 넣을 때 방문 처리해 같은 칸의 중복 집계 방지
                    visited[nextRow][nextCol] = simulationId;
                    queue[tail++] = nextRow * cols + nextCol;
                    spread++;
                }
            }

            return spread;
        }
    }
}
