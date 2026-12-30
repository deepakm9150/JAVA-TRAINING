import java.util.Arrays;
public class AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i = 0, j = 0;
        while (i < g.length && j < s.length) {
            if (g[i] <= s[j]) {
                i++;
            }
            j++;
        }
        return i;
    }
    public static void main(String[] args) {
        AssignCookies assignCookies = new AssignCookies();
        int[] g1 = {1, 2, 3};
        int[] s1 = {1, 1};
        System.out.println(assignCookies.findContentChildren(g1, s1)); 

        int[] g2 = {1, 2};
        int[] s2 = {1, 2, 3};
        System.out.println(assignCookies.findContentChildren(g2, s2)); 
    }
}
