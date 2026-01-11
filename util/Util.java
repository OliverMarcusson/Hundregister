package util;
public class Util {
    public static String capitalize(String str) {
        if (str.length() == 1) {
            return str.toUpperCase();
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    public static void printfln(String format, Object... args) {
        System.out.println(String.format(format, args));
    }

    public static void printf(String format, Object... args) {
        System.out.print(String.format(format, args));
        System.out.flush();
    }
}
