import java.io.*;
public class LogFileProcessing {
    public static void main(String[] args) throws Exception {
        String logFile = "server.log";
        try(BufferedReader br = new BufferedReader(new FileReader(logFile))){
            String line;
            while((line = br.readLine()) != null){
                if(line.contains("200")){
                    System.out.println(line);
                }
            }

        }catch(Exception e){

            // todo: handle exception
            System.out.println("Error processing logfile" + e.getMessage());
        }
        
    }
    
}

// 2nd chapter:
/*
 * what is the use of inet address class?explain the basic features of inet address class.
 * what is the use of inet4addressclass,expalin with suitable example.
 * what is the use of inet6addressclass,expalin with suitable example.
 * how do you perfrom testing reachabilty.explain with example.
 * explain about network interface program with suitable program.
 * this is 5 marks.
 * what is the use of inetaddresss class ? write a program to retrieved the ip and mac addreess.
 * write a program to show the ip and mac adress of the system an also check if the ip address is ipv4 and ipv6.
 
 */
