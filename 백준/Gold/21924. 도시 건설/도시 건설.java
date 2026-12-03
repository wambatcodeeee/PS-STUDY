import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int[] parent;

  static class Edge implements Comparable<Edge>{
    int a, b, c;

    Edge(int a, int b, int c){
      this.a = a;
      this.b = b;
      this.c = c;
    }

    public int compareTo(Edge o){
      return Integer.compare(this.c, o.c);
    }
  }

  static int find(int v){
    if(parent[v] == v) return v;
    return parent[v] = find(parent[v]);
  }

  static boolean union(int a, int b){
    int fa = find(a);
    int fb = find(b);

    if(fa != fb) {
      parent[fa] = fb;
      return true;
    }
    return false;
  }

  public static void main(String[] args) throws IOException{
    st = new StringTokenizer(br.readLine());
    int N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());

    List<Edge> list = new ArrayList<>();
    long total = 0;
    for(int i = 0;i < M;i++) {
      st = new StringTokenizer(br.readLine());
      int a = Integer.parseInt(st.nextToken());
      int b = Integer.parseInt(st.nextToken());
      int c = Integer.parseInt(st.nextToken());
      list.add(new Edge(a, b, c));
      total += c;
      }

      Collections.sort(list);

      parent = new int[N + 1];
      for(int i = 1;i <= N;i++) parent[i] = i;

      long result = 0, count = 0;
      for(Edge e : list){
        if(union(e.a, e.b)) {
          result += e.c;
          count++;
        }
        if(count == N - 1) break;
      }
      
      bw.write(String.valueOf(count == N - 1 ? total - result : -1));
      bw.flush();
      bw.close();
  }
}