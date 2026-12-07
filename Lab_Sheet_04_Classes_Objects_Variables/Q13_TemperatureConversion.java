// Question 13: Create a class Temperature with a field celsius and a class variable scale = "Celsius". Use local variables to convert into Fahrenheit and Kelvin.

public class Q13_TemperatureConversion {
    double celsius;
    static String scale = "Celsius";

    void convert(double c) {
        this.celsius = c;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double kelvin = celsius + 273.15;
        System.out.println(celsius + " " + scale + " = " + fahrenheit + " F | " + kelvin + " K");
    }

    public static void main(String[] args) {
        Q13_TemperatureConversion t = new Q13_TemperatureConversion();
        t.convert(25.0);
    }
}
