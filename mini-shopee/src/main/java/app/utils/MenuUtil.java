package app.utils;

/**
 * MenuUtil — util tampilan sederhana untuk CLI.
 */
public class MenuUtil {
    public static void hr() {
        System.out.println("============================================");
    }

    public static void title(String t) {
        hr();
        System.out.println(t);
        hr();
    }
}