package no_1916;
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
문제: 백준 1916번 - 최소비용 구하기

로직
- 도시를 정점, 버스 노선을 비용이 있는 단방향 간선으로 저장한다.
- 출발 도시의 비용을 0으로 설정하고 다익스트라를 실행한다.
- 우선순위 큐에서 도착 도시의 최소 비용이 확정되면 출력한다.

핵심 구현
- dist[city]에 출발 도시에서 해당 도시까지 찾은 최소 비용을 저장한다.
- 우선순위 큐에서 누적 비용이 가장 작은 도시를 먼저 꺼낸다.
- 현재까지의 비용에 다음 버스 비용을 더한 값이 dist[next]보다 작으면 갱신하고 큐에 넣는다.

포인트
- 큐에서 꺼낸 비용이 dist[city]보다 크면 이미 더 저렴한 경로를 찾았으므로 건너뛴다.
- 도착 도시가 큐에 들어갈 때는 더 저렴한 경로가 남아 있을 수 있다. 유효한 상태로 큐에서 꺼냈을 때 탐색을 종료한다.
- 버스 노선은 출발 도시의 인접 리스트에만 추가한다.

회고
- 같은 도시가 여러 비용으로 큐에 들어갈 수 있어, 꺼낼 때 dist를 확인하면 불필요한 탐색을 줄일 수 있었다.
*/
public class No1916 {
    public class Main {
        private static class Bus {
            final int to;
            final int cost;

            Bus(int to, int cost) {
                this.to = to;
                this.cost = cost;
            }
        }

        private static class State {
            final int city;
            final int cost;

            State(int city, int cost) {
                this.city = city;
                this.cost = cost;
            }
        }

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            int n = Integer.parseInt(br.readLine());
            int m = Integer.parseInt(br.readLine());

            List<List<Bus>> graph = new ArrayList<>(n + 1);
            for (int city = 0; city <= n; city++) {
                graph.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int from = Integer.parseInt(st.nextToken());
                int to = Integer.parseInt(st.nextToken());
                int cost = Integer.parseInt(st.nextToken());

                graph.get(from).add(new Bus(to, cost));
            }

            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());

            System.out.println(dijkstra(graph, start, end));
        }

        private static int dijkstra(List<List<Bus>> graph, int start, int end) {
            int[] dist = new int[graph.size()];
            Arrays.fill(dist, Integer.MAX_VALUE);

            PriorityQueue<State> queue =
                    new PriorityQueue<>(Comparator.comparingInt(state -> state.cost));

            dist[start] = 0;
            queue.offer(new State(start, 0));

            while (!queue.isEmpty()) {
                State current = queue.poll();

                if (current.cost > dist[current.city]) {
                    continue;
                }

                if (current.city == end) {
                    return current.cost;
                }

                for (Bus bus : graph.get(current.city)) {
                    int nextCost = current.cost + bus.cost;

                    if (nextCost < dist[bus.to]) {
                        dist[bus.to] = nextCost;
                        queue.offer(new State(bus.to, nextCost));
                    }
                }
            }

            return dist[end];
        }
    }
}
