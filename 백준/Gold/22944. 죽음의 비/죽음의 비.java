import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int N, H, D;
  static char[][] map;
  static int[][] visited;
  static int[] dx = {0, 0, -1, 1};
  static int[] dy = {-1, 1, 0, 0};
  static Queue<Node> queue = new LinkedList<>();

  static class Node{
    int x, y, hp, umhp, count;

    public Node(int x, int y, int hp, int umhp, int count){
      this.x = x;
      this.y = y;
      this.hp = hp;
      this.umhp = umhp;
      this.count = count;
    }
  }

  static int bfs(int y, int x){
    visited[y][x] = H;
    queue.offer(new Node(x, y, H, 0, 0));

    while(!queue.isEmpty()){
      Node current = queue.poll();
      for(int i = 0;i < 4;i++){
        int nx = current.x + dx[i];
        int ny = current.y + dy[i];

        if(nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
        if(map[ny][nx] == 'E') return current.count + 1;

        int hp = current.hp;
        int umhp = current.umhp;

        if(map[ny][nx] == 'U') umhp = D;
        if(umhp > 0) umhp--;
        else hp--;
        if(hp <= 0) continue;

        if(visited[ny][nx] >= hp + umhp) continue;
        visited[ny][nx] = hp + umhp;
        queue.offer(new Node(nx, ny, hp, umhp, current.count + 1));
      }
    }

    return -1;
  }

  public static void main(String[] args) throws IOException{
    st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    H = Integer.parseInt(st.nextToken());
    D = Integer.parseInt(st.nextToken());

    map = new char[N][N];
    visited = new int[N][N];

    for (char[] row : map) Arrays.fill(row, '.');
    int x = 0, y = 0;
    for(int i = 0;i < N;i++){
      String line = br.readLine();
      for(int j = 0;j < N;j++){
        char current = line.charAt(j);
        if(current == 'S'){
          map[i][j] = 'S';
          x = j;
          y = i;
        }
        else if(current == 'U') map[i][j] = 'U';
        else if(current == 'E') map[i][j] = 'E';
      }
    }

    int result = bfs(y, x);

    bw.write(String.valueOf(result));
    bw.flush();
    bw.close();
  }
}