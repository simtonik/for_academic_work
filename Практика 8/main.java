import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        String pattern = scanner.nextLine();

        System.out.println(RabinKarp.findFirst(text, pattern));
    }
}

class RabinKarp {
    private static final long BASE = 31;
    private static final long MOD = 1_000_000_007;

    static int findFirst(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m == 0) {
            return 0;
        }

        if (m > n) {
            return -1;
        }

        long patternHash = 0;
        long windowHash = 0;
        long highestPower = 1;

        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + code(pattern.charAt(i))) % MOD;
            windowHash = (windowHash * BASE + code(text.charAt(i))) % MOD;

            if (i < m - 1) {
                highestPower = (highestPower * BASE) % MOD;
            }
        }

        for (int start = 0; start <= n - m; start++) {
            if (patternHash == windowHash && matches(text, pattern, start)) {
                return start;
            }

            if (start < n - m) {
                long outgoing = code(text.charAt(start));
                long incoming = code(text.charAt(start + m));

                windowHash = (windowHash - outgoing * highestPower % MOD + MOD) % MOD;

                windowHash = (windowHash * BASE + incoming) % MOD;
            }
        }

        return -1;
    }

    private static int code(char symbol) {
        return symbol - 'a' + 1;
    }

    private static boolean matches(String text, String pattern, int start) {
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false;
            }
        }

        return true;
    }
}
