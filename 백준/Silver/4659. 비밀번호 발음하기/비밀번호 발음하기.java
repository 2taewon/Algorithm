import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s1;
        char[] arr;
        arr = new char[]{'a', 'e', 'i', 'o', 'u'};
        int m_contain = 0;
        int m_cnt = 0;
        int z_cnt = 0;

        while(true) {
            s1 = br.readLine();
            if(s1.equals("end")){
                break;
            }

            for(int i = 0; i < s1.length(); i++) {
                if(i != s1.length() - 1 && s1.charAt(i) == s1.charAt(i+1) && s1.charAt(i) !=('e') && s1.charAt(i) !=('o')) {
                    System.out.println("<"+s1+">"+ " is not acceptable.");
                    break;
                };
              int result = Arrays.binarySearch(arr, s1.charAt(i));
                  if(result < 0) {
                      m_cnt = 0;
                      z_cnt++;

                  }
                  else {
                      z_cnt = 0;
                      m_cnt++;
                      m_contain++;
                  }
                if(m_cnt == 3 || z_cnt == 3) {
                    System.out.println("<"+s1+">"+ " is not acceptable.");
                    break;
                }
                if(i == s1.length() - 1 && m_contain == 0) {
                    System.out.println("<"+s1+">"+ " is not acceptable.");
                }
                else if (i == s1.length() - 1 && m_contain != 0) {
                    System.out.println("<"+s1+">"+ " is acceptable.");
                }
            }
            m_contain = 0;
            m_cnt = 0;
            z_cnt = 0;
        }


    }
}