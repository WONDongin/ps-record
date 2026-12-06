package no_18428;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/*
문제: 감시 피하기

로직
- 빈 칸에서 장애물을 놓을 위치 세 곳을 조합으로 선택한다.
- 장애물을 세 개 놓으면 모든 선생님의 상하좌우 시야를 검사한다.

핵심 구현
- 다음 탐색을 현재 인덱스의 다음 칸부터 시작해 같은 조합을 중복 검사하지 않는다.
- 재귀 호출에서 돌아오면 장애물을 제거해 복도 상태를 복원한다.

포인트
- 시야 검사 중 장애물을 만나면 해당 방향의 탐색을 끝낸다.
- 학생이 한 명이라도 보이면 현재 배치를 실패로 처리한다.

회고
- 장애물 배치와 시야 검사를 분리해 조합 생성과 판정 조건을 각각 확인하기 쉽다.
*/
public class No18428 {
    public class Main {
        private static final int[] ROW_STEP = {-1, 1, 0, 0};
        private static final int[] COLUMN_STEP = {0, 0, -1, 1};
        private static final int OBSTACLE_COUNT = 3;

        private static int size;
        private static char[][] hallway;
        private static final List<int[]> emptyCells = new ArrayList<>();
        private static final List<int[]> teachers = new ArrayList<>();

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            size = Integer.parseInt(reader.readLine());
            hallway = new char[size][size];

            for (int row = 0; row < size; row++) {
                StringTokenizer tokens = new StringTokenizer(reader.readLine());
                for (int column = 0; column < size; column++) {
                    char cell = tokens.nextToken().charAt(0);
                    hallway[row][column] = cell;
                    if (cell == 'X') {
                        emptyCells.add(new int[]{row, column});
                    } else if (cell == 'T') {
                        teachers.add(new int[]{row, column});
                    }
                }
            }

            System.out.println(placeObstacles(0, OBSTACLE_COUNT) ? "YES" : "NO");
        }

        private static boolean placeObstacles(int start, int remaining) {
            if (remaining == 0) {
                return studentsAreHidden();
            }

            for (int index = start; index <= emptyCells.size() - remaining; index++) {
                int[] cell = emptyCells.get(index);
                hallway[cell[0]][cell[1]] = 'O';
                boolean hidden = placeObstacles(index + 1, remaining - 1);
                hallway[cell[0]][cell[1]] = 'X';

                if (hidden) {
                    return true;
                }
            }
            return false;
        }

        private static boolean studentsAreHidden() {
            for (int[] teacher : teachers) {
                for (int direction = 0; direction < ROW_STEP.length; direction++) {
                    int row = teacher[0] + ROW_STEP[direction];
                    int column = teacher[1] + COLUMN_STEP[direction];

                    while (row >= 0 && row < size && column >= 0 && column < size
                            && hallway[row][column] != 'O') {
                        if (hallway[row][column] == 'S') {
                            return false;
                        }
                        row += ROW_STEP[direction];
                        column += COLUMN_STEP[direction];
                    }
                }
            }
            return true;
        }
    }
}
