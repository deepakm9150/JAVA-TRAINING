
import java.util.HashMap;
import java.util.Scanner;

public class HashPractice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        HashMap<String, Integer> map = new HashMap<>();

        map.put("Alphabets", 0);
        map.put("Vowels", 0);
        map.put("Consonants", 0);
        map.put("Integers", 0);
        map.put("Special Characters", 0);
        map.put("Spaces", 0);

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') ||
                (ch >= 'a' && ch <= 'z')) {
                map.put("Alphabets", map.get("Alphabets") + 1);
                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' ||
                    ch == 'O' || ch == 'U') {

                    map.put("Vowels", map.get("Vowels") + 1);
                }
                else {
                    map.put("Consonants", map.get("Consonants") + 1);
                }
            }

            else if (ch >= '0' && ch <= '9') {

                map.put("Integers", map.get("Integers") + 1);
            }


            else if (ch == ' ') {

                map.put("Spaces", map.get("Spaces") + 1);
            }

            else {

                map.put("Special Characters",
                        map.get("Special Characters") + 1);
            }
        }

        System.out.println("\nRESULT:");

        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        sc.close();
    }
}
