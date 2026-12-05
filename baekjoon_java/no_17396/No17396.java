package no_17396;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;
/*
문제: 백준 17396번 백도어

로직
- 적의 시야에 보이는 분기점은 이동할 수 없으므로 연결된 길을 그래프에서 제외한다.
- 목적지인 N - 1번 분기점은 시야에 보이더라도 도착할 수 있도록 예외 처리한다.
- 0번 분기점에서 다익스트라를 실행해 목적지까지의 최소 이동 시간을 구한다.

핵심 구현
- 통과할 수 있는 길을 양방향 인접 리스트에 저장한다.
- PriorityQueue에서 누적 시간이 가장 작은 상태부터 꺼낸다.
- 꺼낸 상태의 시간이 distance 배열의 값과 다르면 이미 더 짧은 경로를 찾았으므로 건너뛴다.
- 목적지를 꺼내면 해당 시간을 반환하고, 큐가 빌 때까지 도달하지 못하면 -1을 반환한다.

포인트
- 간선을 걸러내기 전에 blocked[target]을 false로 바꿔 목적지로 연결되는 길을 남긴다.
- 누적 이동 시간은 int 범위를 넘을 수 있으므로 long으로 저장한다.
- Java 11에서 컴파일할 수 있도록 Edge와 State를 static class로 선언한다.

회고
- 그래프를 만드는 단계에서 통행 조건을 처리해 다익스트라 내부에서는 거리 갱신에 집중할 수 있었다.
*/
public class No17396 {
    public class Main {
        private static class Edge {
            final int to;
            final int time;

            Edge(int to, int time) {
                this.to = to;
                this.time = time;
            }
        }

        private static class State {
            final int node;
            final long time;

            State(int node, long time) {
                this.node = node;
                this.time = time;
            }
        }

        public static void main(String[] args) throws IOException {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer tokens = new StringTokenizer(reader.readLine());

            int nodeCount = Integer.parseInt(tokens.nextToken());
            int edgeCount = Integer.parseInt(tokens.nextToken());
            int target = nodeCount - 1;

            boolean[] blocked = new boolean[nodeCount];
            tokens = new StringTokenizer(reader.readLine());
            for (int node = 0; node < nodeCount; node++) {
                blocked[node] = Integer.parseInt(tokens.nextToken()) == 1;
            }
            blocked[target] = false;

            List<List<Edge>> graph = new ArrayList<>(nodeCount);
            for (int node = 0; node < nodeCount; node++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 0; i < edgeCount; i++) {
                tokens = new StringTokenizer(reader.readLine());
                int from = Integer.parseInt(tokens.nextToken());
                int to = Integer.parseInt(tokens.nextToken());
                int time = Integer.parseInt(tokens.nextToken());

                if (blocked[from] || blocked[to]) {
                    continue;
                }

                graph.get(from).add(new Edge(to, time));
                graph.get(to).add(new Edge(from, time));
            }

            System.out.println(shortestTime(graph, target));
        }

        private static long shortestTime(List<List<Edge>> graph, int target) {
            long[] distance = new long[graph.size()];
            Arrays.fill(distance, Long.MAX_VALUE);
            distance[0] = 0;

            PriorityQueue<State> queue =
                    new PriorityQueue<>(Comparator.comparingLong(state -> state.time));
            queue.offer(new State(0, 0));

            while (!queue.isEmpty()) {
                State current = queue.poll();
                if (current.time != distance[current.node]) {
                    continue;
                }
                if (current.node == target) {
                    return current.time;
                }

                for (Edge edge : graph.get(current.node)) {
                    long nextTime = current.time + edge.time;
                    if (nextTime < distance[edge.to]) {
                        distance[edge.to] = nextTime;
                        queue.offer(new State(edge.to, nextTime));
                    }
                }
            }

            return -1;
        }
    }
}
