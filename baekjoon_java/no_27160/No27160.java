package no_27160;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
/*
문제: 할리갈리 (27160)

로직
- 과일 이름과 개수를 입력받아 HashMap에 저장한다.
- 같은 과일이 등장하면 기존 개수에 누적한다.
- 모든 입력이 끝난 후 개수가 정확히 5인 과일이 있는지 확인한다.

핵심 구현
- StringTokenizer로 과일 이름과 개수를 분리한다.
- getOrDefault()를 사용해 과일별 개수를 누적한다.
- containsValue(5)를 사용해 조건 충족 여부를 확인한다.

포인트
- 과일 이름과 개수는 같은 줄에서 입력받는다.
- 개수가 5 이상이 아닌 정확히 5인 경우를 확인한다.
- containsValue()가 전체 값을 검사하므로 별도의 반복문이 필요 없다.

회고
- readLine()으로 각각 입력받으면서 발생한 오류를
  StringTokenizer를 사용해 해결했다.
- HashMap의 containsValue()를 활용해 불필요한 반복문을 제거했다.
*/
public class No27160 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        Map<String, Integer> map = new HashMap<>();

        for(int i = 0; i < N; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());

            String fruit = st.nextToken();
            int count = Integer.parseInt(st.nextToken());

            map.put(fruit, map.getOrDefault(fruit, 0) + count);
        }

        if (map.containsValue(5)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
