import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        String inputFile = "input.txt";
        if (args.length > 0) {
            inputFile = args[0];
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                StringTokenizer tokenizer = new StringTokenizer(line);
                if (tokenizer.countTokens() < 3) {
                    continue;
                }

                int a = Integer.parseInt(tokenizer.nextToken());
                int b = Integer.parseInt(tokenizer.nextToken());
                int c = Integer.parseInt(tokenizer.nextToken());

                if (a == 0 && b == 0 && c == 0) {
                    break;
                }

                if (isRightTriangle(a, b, c)) {
                    System.out.println("right");
                } else {
                    System.out.println("wrong");
                }
            }
        }
    }

    private static boolean isRightTriangle(int a, int b, int c) {
        int x = Math.max(a, Math.max(b, c));
        int y, z;

        if (x == a) {
            y = b;
            z = c;
        } else if (x == b) {
            y = a;
            z = c;
        } else {
            y = a;
            z = b;
        }

        return x * x == y * y + z * z;
    }
}
