import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.print("$ ");
            String txt = sc.nextLine();

            // 1. Check for exit
            if(txt.startsWith("exit")){
                break;
            }
            // 2. Check for echo
            else if (txt.startsWith("echo ")) {
                System.out.println(txt.substring(5));
            }
            // 3. Check for type
            else if (txt.startsWith("type ")){
                String after_space = txt.substring(5);

                // Step A: First, check if it is a built-in command
                if(after_space.equals("echo") || after_space.equals("exit") || after_space.equals("type")){
                    System.out.println(after_space + " is a shell builtin");
                }
                // Step B: If not a built-in, search the computer's PATH
                else {
                    String pathEnv = System.getenv("PATH");
                    
                    // Make sure the PATH is not empty
                    if (pathEnv != null) {
                        String[] folders_path = pathEnv.split(":");
                        boolean isFound = false;

                        // Look inside every folder
                        for(String folder : folders_path){
                            File file = new File(folder, after_space);

                            // If the program is found, print it and stop looking
                            if(file.exists() && file.canExecute()){
                                System.out.println(after_space + " is " + file.getAbsolutePath());
                                isFound = true;
                                break;
                            }
                        }

                        // If we checked all folders and found nothing
                        if(!isFound){
                            System.out.println(after_space + ": not found");
                        }
                    } else {
                        System.out.println(after_space + ": not found");
                    }
                }
            }
            // 4. Handle anything else
            else{
                System.out.println(txt + ": command not found");
            }
        }
    }
}