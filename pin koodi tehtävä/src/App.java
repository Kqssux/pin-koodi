import java.util.Scanner;

public class App {
    /**
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        

        String oikeaPin="2555";
        String kayttajanPin = "";

        Scanner in = new Scanner(System.in);

        {
            System.out.println("Anna PIN");
        kayttajanPin = in.nextLine();

        if (oikeaPin.equals(kayttajanPin))
        {
            System.out.println("kirjauduit onnistuneesti");
        
        }
        else 
        {
            System.out.println("Väärin");
        }
    } 
    while (true);// loopin loppu.
       

    

    }
}
