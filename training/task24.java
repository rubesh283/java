import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class task24 { 
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Current Time: " + now.format(formatter));
    }
}