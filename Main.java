import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        
        String input;
        int year;
        String output;

        input = JOptionPane.showInputDialog("Enter a year");
        year = Integer.parseInt(input);

        if(((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0)){

            output = "The year " + year + " is a Leap Year";
        }
        else{
            output = "The year " + year + " is not a Leap Year";
        }
        
        JOptionPane.showMessageDialog(null, output );
    }
}
