import java.io.File;
import java.io.IOException;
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
                String input = txt.substring(5);
                StringBuilder result = new StringBuilder();
                boolean inSingleQuotes = false;
                boolean lastWasSpace = false;

                // Read the text exactly one letter at a time
                for (int i = 0; i < input.length(); i++) {
                    char c = input.charAt(i);

                    // Turn the quote switch on or off
                    if (c == '\'') {
                        inSingleQuotes = !inSingleQuotes;
                        lastWasSpace = false;
                    } 
                    // Handle spaces outside of quotes
                    else if (c == ' ' && !inSingleQuotes) {
                        if (!lastWasSpace) {
                            result.append(' ');
                            lastWasSpace = true;
                        }
                    } 
                    // Print all other normal letters
                    else {
                        result.append(c);
                        lastWasSpace = false;
                    }
                }
                
                // Print the final result and remove floating edges
                System.out.println(result.toString().trim());
            }
            else if (txt.startsWith("pwd")){
                System.out.println(System.getProperty("user.dir"));
            }
            else if (txt.startsWith("cd ")){
                String path =  txt.substring(3);
                File folder;

                if (path.startsWith("~")){
                    String expandedPath =  path.replaceFirst("~" , System.getenv("HOME")    );
                    folder =  new File(expandedPath);
                }
                else if (path.startsWith("/")) {
                    folder = new File(path);
                } 
                // Step 2: Otherwise, it is a Relative Path
                else {
                    folder = new File(System.getProperty("user.dir"), path);
                }


                if(folder.exists()){
                    System.setProperty("user.dir" , folder.getCanonicalPath());
                }
                else{
                    System.out.println("cd: " + path + ": No such file or directory");
                }
            }
            // 3. Check for type
            else if (txt.startsWith("type ")){
                String after_space = txt.substring(5);

                if(after_space.equals("echo") || after_space.equals("exit") || after_space.equals("type") || after_space.equals("pwd") || after_space.equals("cd")){
                    System.out.println(after_space + " is a shell builtin");
                }
                else {
                    String pathEnv = System.getenv("PATH");
                    
                    if (pathEnv != null) {
                        String[] folders_path = pathEnv.split(":");
                        boolean isFound = false;

                        for(String folder : folders_path){
                            File file = new File(folder, after_space);

                            if(file.exists() && file.canExecute()){
                                System.out.println(after_space + " is " + file.getAbsolutePath());
                                isFound = true;
                                break;
                            }
                        }

                        if(!isFound){
                            System.out.println(after_space + ": not found");
                        }
                    } else {
                        System.out.println(after_space + ": not found");
                    }
                }
            }
            // 4. Run external programs!
            else {
                // Chop the text into an array of words
                String[] commandArgs = txt.split(" ");
                
                try {
                    // Create the robot and give it the words
                    ProcessBuilder pb = new ProcessBuilder(commandArgs);
                    
                    // Connect the output to our screen
                    pb.inheritIO();
                    
                    // Start the program
                    Process process = pb.start();
                    
                    // Wait for it to finish
                    process.waitFor();
                    
                } catch (IOException e) {
                    // If the program is not found or fails to start
                    System.out.println(txt + ": command not found");
                }
            }
        }
    }
}