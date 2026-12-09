public class Main {

    public static double average(double[] temps) {
        double sum = 0;
        for (int i = 0; i < temps.length; i++) {
        sum = sum + temps[i];
    }
        double average = sum / temps.length;
        return average;
    }
public static void main(String[] args) {
    double[] temps = {21.5, 23.0, 19.5, 25.0, 22.5, 18.0, 24.5};
    System.out.println(average(temps));
}
}