import java.util.Scanner;

public class Main {
    static String recommend(double moisture, double temp, double humidity, double rain) {
        if (!Double.isFinite(moisture) || !Double.isFinite(temp) || !Double.isFinite(humidity) || !Double.isFinite(rain)
            || moisture < 0 || moisture > 100 || humidity < 0 || humidity > 100 || rain < 0 || rain > 100 || temp < -50 || temp > 65)
            throw new IllegalArgumentException("Invalid environmental readings");
        if (rain >= 70) return "WAIT: rain likely";
        if (moisture >= 60) return "WAIT: adequate moisture";
        if (moisture < 30 && temp >= 30 && humidity < 60) return "IRRIGATE: high water demand";
        if (moisture < 40) return "IRRIGATE: low moisture";
        return "MONITOR: reassess later";
    }
    static void check(String expected, String actual) {
        if (!actual.startsWith(expected)) throw new AssertionError(actual);
    }
    static void test() {
        check("WAIT",recommend(20,35,40,90)); check("WAIT",recommend(65,35,40,0));
        check("IRRIGATE",recommend(20,35,40,0)); check("MONITOR",recommend(50,25,70,0));
        check("IRRIGATE",recommend(35,25,70,0));
        try { recommend(-1,25,50,0); throw new AssertionError("Invalid moisture accepted"); } catch(IllegalArgumentException expected) {}
        System.out.println("6 checks passed");
    }
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { test(); return; }
        try (Scanner sc=new Scanner(System.in)) {
            System.out.println("Enter moisture %, temperature C, humidity %, rain probability %:");
            System.out.println(recommend(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble()));
        } catch (RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); }
    }
}
