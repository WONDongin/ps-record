package no_2667;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
/*
문제: 백준 2667번 - 단지번호붙이기

로직
- 지도를 한 칸씩 확인하다가 아직 방문하지 않은 집을 만나면 BFS를 시작한다.
- 상하좌우로 연결된 집을 모두 방문하며 단지에 속한 집의 수를 센다.
- 단지별 집의 수를 오름차순으로 정렬한 뒤, 전체 단지 수와 각 단지의 크기를 출력한다.

핵심 구현
- 집이 있고 방문한 적 없는 칸만 큐에 넣는다.
- 큐에 넣는 순간 방문 처리해 같은 집이 여러 번 들어가는 것을 막는다.
- BFS가 한 번 끝날 때마다 탐색한 집의 수를 리스트에 저장한다.

포인트
- 대각선에 있는 집은 같은 단지로 연결되지 않는다.
- 지도는 숫자가 붙어서 들어오므로 charAt으로 한 칸씩 읽는다.
- 단지별 크기가 같아도 각각 저장하고 출력한다.

회고
- BFS를 시작한 횟수가 단지 수이고, 한 번의 BFS에서 방문한 집의 수가 단지 크기라는 점을 기준으로 구현했다.
*/
public class No2667 {
    public class Main {
        private static final int[] DR = {-1, 1, 0, 0};
        private static final int[] DC = {0, 0, -1, 1};

        private static int n;
        private static char[][] map;
        private static boolean[][] visited;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            n = Integer.parseInt(br.readLine());

            map = new char[n][];
            visited = new boolean[n][n];

            for (int row = 0; row < n; row++) {
                map[row] = br.readLine().toCharArray();
            }

            List<Integer> complexSizes = new ArrayList<>();

            for (int row = 0; row < n; row++) {
                for (int col = 0; col < n; col++) {
                    if (map[row][col] == '1' && !visited[row][col]) {
                        complexSizes.add(bfs(row, col));
                    }
                }
            }

            Collections.sort(complexSizes);

            StringBuilder answer = new StringBuilder();
            answer.append(complexSizes.size()).append('\n');

            for (int size : complexSizes) {
                answer.append(size).append('\n');
            }

            System.out.print(answer);
        }

        private static int bfs(int startRow, int startCol) {
            Queue<int[]> queue = new ArrayDeque<>();
            visited[startRow][startCol] = true;
            queue.offer(new int[]{startRow, startCol});

            int size = 0;

            while (!queue.isEmpty()) {
                int[] current = queue.poll();
                size++;

                for (int direction = 0; direction < 4; direction++) {
                    int nextRow = current[0] + DR[direction];
                    int nextCol = current[1] + DC[direction];

                    if (nextRow < 0 || nextRow >= n || nextCol < 0 || nextCol >= n) {
                        continue;
                    }

                    if (map[nextRow][nextCol] == '1' && !visited[nextRow][nextCol]) {
                        visited[nextRow][nextCol] = true;
                        queue.offer(new int[]{nextRow, nextCol});
                    }
                }
            }

            return size;
        }
    }
}
