import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int M, N, K;
  static int[][] visited;
  static int[][] map;
  static int[] dx = {0, 0, -1, 1};
  static int[] dy = {-1, 1, 0, 0};

  static class Node{
    int x;
    int y;

    public Node(int x, int y){
      this.x = x;
      this.y = y;
    }
  }

  static void bfs(int y, int x){
    Queue<Node> queue = new LinkedList<>();
    visited[y][x] = 1;
    queue.offer(new Node(x, y));

    while(!queue.isEmpty()){
      Node current = queue.poll();

      for(int i = 0;i < 4;i++){
        int nx = dx[i] + current.x;
        int ny = dy[i] + current.y;

        if(nx >= 0 && nx < M && ny >= 0 && ny < N){
          if(map[ny][nx] != 0 && visited[ny][nx] == 0){
            queue.offer(new Node(nx, ny));
            visited[ny][nx] = 1;
          }
        }
      }
    }
  }

  public static void main(String[] args) throws IOException{
    int testCase = Integer.parseInt(br.readLine());
    StringBuilder sb = new StringBuilder();

    while(testCase --> 0){
      st = new StringTokenizer(br.readLine());
      M = Integer.parseInt(st.nextToken());
      N = Integer.parseInt(st.nextToken());
      K = Integer.parseInt(st.nextToken());

      map = new int[N][M];
      visited = new int[N][M];
      int result = 0;

      for(int i = 0;i < K;i++){
        st = new StringTokenizer(br.readLine());
        int X = Integer.parseInt(st.nextToken());
        int Y = Integer.parseInt(st.nextToken());
        map[Y][X] = 1;
      }

      for(int i = 0;i < N;i++){
        for(int j = 0;j < M;j++){
          if(map[i][j] == 1 && visited[i][j] != 1){
            bfs(i, j);
            result++;
          }
        }
      }

      bw.write(String.valueOf(result) + "\n");
    }
    bw.flush();
    bw.close();
  }
}