package util;

import java.util.Scanner;

public class InputReader {
    private Scanner scanner;
    private static boolean alreadyCreated = false;

    public InputReader(Scanner scanner) {
        if (InputReader.alreadyCreated) {
            throw new IllegalStateException("An 'InputReader' instance has already been created in this program.");
        }

        this.scanner = scanner;
        InputReader.alreadyCreated = true;
    }

    public InputReader() {
        this(new Scanner(System.in));
    }

    public String readLine(String prompt) {
        boolean accepted = false;
        String read = "";
        
        while (!accepted) {
            accepted = true;
            
            Util.printf(prompt + "?>");
            read = this.scanner.nextLine().strip();

            if (read.isBlank()) {
                Util.printfln("[ERROR] Input can not be empty or only contain whitespaces, try again.");
                accepted = false;
            }
        }
        return read;
    }

    public int readInt(String prompt) {
        boolean accepted = false;
        int read = 0;

        while (!accepted) {
            Util.printf(prompt + "?>");
            read = this.scanner.nextInt();
            this.scanner.nextLine();
            if (read >= 0) {accepted = true; break;}
            Util.printfln("[ERROR] Number can not be negative, try again.");
        }
        return read;
    }

    public double readDouble(String prompt) {
        boolean accepted = false;
        double read = 0;

        while (!accepted) {
            Util.printf(prompt + "?>");
            read = this.scanner.nextDouble();
            this.scanner.nextLine();
            if (read >= 0) {accepted = true; break;}
            Util.printfln("[ERROR] Number can not be negative, try again.");
        }
        return read;
    }

    public void close() {
        this.scanner.close();
    }
}
