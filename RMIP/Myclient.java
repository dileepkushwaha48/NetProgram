import java.rmi.*;


public class Myclient {
    public static void main(String[] args){
        try{
            Adder stub = (Adder) Naming.lookUp("rmi://localhost:5000/stub");
            System.out.println(stub.add(10,5));
        }catch(Exception e){

        }
    }
    
}
