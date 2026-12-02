package no_16928;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;
/*
문제: 뱀과 사다리 게임

로직
- 1번 칸에서 BFS를 시작해 주사위 눈 1부터 6까지의 이동을 탐색한다.
- 100번 칸에 처음 도달한 경로의 주사위 횟수를 출력한다.

핵심 구현
- 사다리와 뱀의 도착 칸을 jump 배열에 저장한다.
- 강제 이동을 적용한 뒤 distance 배열로 최종 칸의 방문 여부를 확인한다.

포인트
- 사다리와 뱀을 타는 이동까지 주사위 한 번에 포함한다.
- 100번 칸을 초과하는 주사위 눈은 탐색에서 제외한다.

회고
- 방문 기준을 강제 이동 후의 칸으로 잡으니 같은 상태를 반복해서 탐색하지 않았다.
*/
public class No16928 {
    public class Main {
        private static final int LAST_SQUARE = 100;

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer tokens = new StringTokenizer(reader.readLine());
            int ladderCount = Integer.parseInt(tokens.nextToken());
            int snakeCount = Integer.parseInt(tokens.nextToken());

            int[] jump = new int[LAST_SQUARE + 1];
            for (int i = 0; i < ladderCount + snakeCount; i++) {
                tokens = new StringTokenizer(reader.readLine());
                int from = Integer.parseInt(tokens.nextToken());
                int to = Integer.parseInt(tokens.nextToken());
                jump[from] = to;
            }

            int[] distance = new int[LAST_SQUARE + 1];
            Arrays.fill(distance, -1);
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            distance[1] = 0;
            queue.addLast(1);

            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                if (current == LAST_SQUARE) {
                    System.out.println(distance[current]);
                    return;
                }

                for (int die = 1; die <= 6 && current + die <= LAST_SQUARE; die++) {
                    int next = current + die;
                    if (jump[next] != 0) {
                        next = jump[next];
                    }
                    if (distance[next] == -1) {
                        distance[next] = distance[current] + 1;
                        queue.addLast(next);
                    }
                }
            }
        }
    }
}
