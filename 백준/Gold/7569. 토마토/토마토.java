import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int[][][] visited;
  static int[] dx = {0, 0, -1, 1, 0, 0};
  static int[] dy = {-1, 1, 0, 0, 0, 0};
  static int[] dz = {0, 0, 0, 0, -1, 1}; 
  static int M, N, H, result;
  static Queue<Tomato> queue = new LinkedList<>();

  static class Tomato{
    int x, y, z, day;

    public Tomato(int x, int y, int z, int day){
      this.x = x;
      this.y = y;
      this.z = z;
      this.day = day;
    }
  }

  static void bfs(){
    while(!queue.isEmpty()){
      Tomato current = queue.poll();
      result = current.day;

      for(int i = 0;i < 6;i++){
        int nx = current.x + dx[i];
        int ny = current.y + dy[i];
        int nz = current.z + dz[i];

        if(nx >= 0 && nx < M && ny >= 0 && ny < N && nz >= 0 && nz < H){
          if(visited[nz][ny][nx] == 0){
            visited[nz][ny][nx] = 1;
            queue.add(new Tomato(nx, ny, nz, current.day + 1));
          }
        }
      }
    }
  }

  public static void main(String[] args) throws IOException{
    st = new StringTokenizer(br.readLine());
    M = Integer.parseInt(st.nextToken());
    N = Integer.parseInt(st.nextToken());
    H = Integer.parseInt(st.nextToken());
    visited = new int[H][N][M];

    for(int i = 0;i < H;i++){
      for(int j = 0;j < N;j++){
        st = new StringTokenizer(br.readLine());
        for(int k = 0;k < M;k++){
          int current = Integer.parseInt(st.nextToken());
          visited[i][j][k] = current;
          if(current == 1) queue.add(new Tomato(k, j, i, 0));
        }
      }
    }
    bfs();

    outer: for(int i = 0;i < H;i++){
      for(int j = 0;j < N;j++){
        for(int k = 0;k < M;k++){
          if(visited[i][j][k] == 0) {
            result = -1;
            break outer;
          }
        }
      }
    }

    bw.write(String.valueOf(result));
    bw.flush();
    bw.close();
  }
}