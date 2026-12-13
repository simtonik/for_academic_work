import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String line = scanner.hasNextLine() ? scanner.nextLine() : "";

        if (isCorrect(line)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    static boolean isCorrect(String line) {
        char[] stack = new char[line.length()];
        int size = 0;

        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);

            if (current == '(' || current == '[' || current == '{') {
                stack[size] = current;
                size++;
            } else {
                if (size == 0) {
                    return false;
                }

                char opening = stack[size - 1];

                if (!matches(opening, current)) {
                    return false;
                }

                size--;
            }
        }

        return size == 0;
    }

    static boolean matches(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }
}
