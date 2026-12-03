import java.util.*;
import java.io.*;

public class Main{
  static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
  static StringTokenizer st;
  static int L, C;
  static char[] password, chars;
  static StringBuilder sb = new StringBuilder();

  static void dfs(int start, int count){
    if(count == L){
      int vowel = 0;
      int consonant = 0;

      for(char c : password){
        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') vowel++;
        else consonant++;
      }

      if(vowel >= 1 && consonant >= 2) sb.append(new String(password)).append("\n");
      return;
    }

    for(int i = start;i < C;i++){
      password[count] = chars[i];
      dfs(i + 1, count + 1);
    }
  }

  public static void main(String[] args) throws IOException {
    st = new StringTokenizer(br.readLine());
    L = Integer.parseInt(st.nextToken());
    C = Integer.parseInt(st.nextToken());
    password = new char[L];
    chars = new char[C];
    st = new StringTokenizer(br.readLine());
    for(int i = 0;i < C;i++) chars[i] = st.nextToken().charAt(0);
    Arrays.sort(chars);
    dfs(0, 0);

    bw.write(sb.toString());
    bw.flush();
    bw.close();
  }
}