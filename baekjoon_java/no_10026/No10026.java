package no_10026;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
문제: 적록색약

로직
- 원본 그림에서 같은 색으로 연결된 구역의 수를 센다.
- 초록색을 빨간색으로 바꾼 뒤 같은 방식으로 구역의 수를 다시 센다.

핵심 구현
- 미방문 칸에서 BFS를 시작할 때마다 구역 수를 하나 늘린다.
- 상하좌우에 있는 같은 색 칸을 큐에 넣으며 방문 처리한다.

포인트
- 큐에 넣는 시점에 방문 처리해 같은 칸을 중복으로 넣지 않는다.
- 두 번째 탐색은 새로운 방문 배열에서 시작한다.

회고
- 색상만 바꿔 두 경우에 같은 구역 탐색 로직을 사용할 수 있다.
*/
public class No10026 {
    public class Main {
        private static final int[] ROW_STEP = {-1, 1, 0, 0};
        private static final int[] COLUMN_STEP = {0, 0, -1, 1};

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            int size = Integer.parseInt(reader.readLine());
            char[][] picture = new char[size][];
            for (int row = 0; row < size; row++) {
                picture[row] = reader.readLine().toCharArray();
            }

            int normalRegions = countRegions(picture);
            for (char[] row : picture) {
                for (int column = 0; column < size; column++) {
                    if (row[column] == 'G') {
                        row[column] = 'R';
                    }
                }
            }
            int colorWeakRegions = countRegions(picture);
            System.out.println(normalRegions + " " + colorWeakRegions);
        }

        private static int countRegions(char[][] picture) {
            int size = picture.length;
            boolean[][] visited = new boolean[size][size];
            int[] queue = new int[size * size];
            int regions = 0;

            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    if (visited[row][column]) {
                        continue;
                    }

                    regions++;
                    char color = picture[row][column];
                    int tail = 0;
                    queue[tail++] = row * size + column;
                    visited[row][column] = true;

                    for (int head = 0; head < tail; head++) {
                        int currentRow = queue[head] / size;
                        int currentColumn = queue[head] % size;

                        for (int direction = 0; direction < ROW_STEP.length; direction++) {
                            int nextRow = currentRow + ROW_STEP[direction];
                            int nextColumn = currentColumn + COLUMN_STEP[direction];
                            if (nextRow >= 0 && nextRow < size && nextColumn >= 0 && nextColumn < size
                                    && !visited[nextRow][nextColumn]
                                    && picture[nextRow][nextColumn] == color) {
                                visited[nextRow][nextColumn] = true;
                                queue[tail++] = nextRow * size + nextColumn;
                            }
                        }
                    }
                }
            }
            return regions;
        }
    }
}
