import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        // System.out.print("$ ");

        Scanner sc = new Scanner(System.in);

        while(true){
            
        System.out.print("$ ");

        String txt = sc.nextLine();

        if(txt.startsWith("exit")){
            break;
        }
        else if (txt.startsWith("echo ")) {
            System.out.println(txt.substring(5));
        }
        else if (txt.startsWith("type ")){
            String after_space = txt.substring(5);

            if(after_space.equals("echo") || after_space.equals("exit") || after_space.equals("type")){
                System.out.println(after_space + " is a shell builtin");
            }
            else{
                System.out.println(after_space + ": not found");
            }
        }
        else{
            System.out.println(txt + ": command not found");
        }

        }

    }
}
