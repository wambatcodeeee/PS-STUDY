import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int mp, mf, ms, mv, result = Integer.MAX_VALUE;
  static Ingredient[] ings;
  static List<Integer> pick = new ArrayList<>();
  static List<Integer> answer = new ArrayList<>();

  static class Ingredient{
    int index, p, f, s, v, cost;

    public Ingredient(int index, int p, int f, int s, int v, int cost){
      this.index = index;
      this.p = p;
      this.f = f;
      this.s = s;
      this.v = v;
      this.cost = cost;
    }
  }

  static void dfs(int start, int p, int f, int s, int v, int cost){
    if(p >= mp && f >= mf && s >= ms && v >= mv){
      if(cost < result){
        result = cost;
        answer = new ArrayList<>(pick);
      }
      return;
    }

    for(int i = start;i < ings.length;i++){
      pick.add(ings[i].index);
      dfs(i + 1, p + ings[i].p, f + ings[i].f, s + ings[i].s, v + ings[i].v, cost + ings[i].cost);
      pick.remove(pick.size() - 1);
    }
  }

  public static void main(String[] args) throws IOException{
    int num = Integer.parseInt(br.readLine());
    ings = new Ingredient[num];
    st = new StringTokenizer(br.readLine());
    mp = Integer.parseInt(st.nextToken());
    mf = Integer.parseInt(st.nextToken());
    ms = Integer.parseInt(st.nextToken());
    mv = Integer.parseInt(st.nextToken());

    for(int i = 0;i < num;i++){
      st = new StringTokenizer(br.readLine());
      int index = i;
      int p = Integer.parseInt(st.nextToken());
      int f = Integer.parseInt(st.nextToken());
      int s = Integer.parseInt(st.nextToken());
      int v = Integer.parseInt(st.nextToken());
      int cost = Integer.parseInt(st.nextToken());
      ings[i] = new Ingredient(index, p, f, s, v, cost); 
    }

    dfs(0, 0, 0, 0, 0, 0);
    StringBuilder sb = new StringBuilder();
    if(result == Integer.MAX_VALUE) sb.append("-1");
    else {
      sb.append(result).append("\n");
      for(int i : answer) sb.append(i + 1).append(" ");
    }
    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }
}