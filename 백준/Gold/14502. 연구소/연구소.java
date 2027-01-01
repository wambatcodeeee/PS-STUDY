import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int n, m, result = 0;
  static int[] dx = {0, 0, -1, 1};
  static int[] dy = {-1, 1, 0, 0};
  static int[][] map;

  static void dfs(int count){
    if(count == 3){
      bfs();
      return;
    }

    for(int i = 0;i < n;i++){
      for(int j = 0;j < m;j++){
        if(map[i][j] != 0) continue;
        map[i][j] = 1;
        dfs(count + 1);
        map[i][j] = 0;
      }
    }
  }

  static void bfs(){
    int[][] copy = new int[n][];
    Queue<int[]> queue = new ArrayDeque<>();
    for(int i = 0;i < n;i++){
      copy[i] = map[i].clone();
      for(int j = 0;j < m;j++){
        if(copy[i][j] == 2) queue.add(new int[]{i, j});
      }
    }

    while(!queue.isEmpty()){
      int[] current = queue.poll();

      for(int i = 0;i < 4;i++){
        int nx = dx[i] + current[0];
        int ny = dy[i] + current[1];

        if(nx < 0 || nx >= n || ny < 0 || ny >= m || copy[nx][ny] != 0) continue;
        copy[nx][ny] = 2;
        queue.add(new int[]{nx, ny});  
      }
    }

    int count = 0;
    for(int[] c : copy){
      for(int r : c){
        if(r == 0) count++;
      }
    }
    result = Math.max(count, result);
  }

  public static void main(String[] args) throws IOException{
    st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    m = Integer.parseInt(st.nextToken());

    map = new int[n][m];
    for(int i = 0;i < n;i++){
      st = new StringTokenizer(br.readLine());
      for(int j = 0;j < m;j++){
        map[i][j] = Integer.parseInt(st.nextToken());
      }
    }
    dfs(0);
    bw.write(String.valueOf(result));
    bw.flush();
    bw.close();
  }
}