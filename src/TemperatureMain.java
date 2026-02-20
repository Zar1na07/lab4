import java.util.Scanner;

public class TemperatureMain {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TemperatureSensor[] sensors=new TemperatureSensor[5];
        double sum=0;
        for (int i=0;i<5;i++) {
            String location=input.nextLine();
            double reading=input.nextDouble();
            input.nextLine();
            sensors[i]=new TemperatureSensor(location, reading);
            sum=sum+sensors[i].getReading();
        }

        double average = sum / 5;
        System.out.println("Average temperature: " + average);
    }
}
