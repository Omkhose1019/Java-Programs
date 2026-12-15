// Serialization and Deserialization ( belongs to io package ) 
// Serialization == Storing objects insides in file if we want to store objects permenently
// Deserialization == 

import java.io.*;
class Employee implements Serializable {
    int empID;
    String empName;

    Employee(int empID , String empName) {
        
        this.empID = empID;
        this.empName = empName;
    }
}
public class F_Handling7 {
    public static void main(String[] args)throws IOException {
        
        FileOutputStream fileout = new FileOutputStream("EmployeeData.txt");
        ObjectOutputStream  objectout = new ObjectOutputStream(fileout);
        
        Employee obj1 = new Employee(1, "om");
        Employee obj2 = new Employee(2, "Amit");

        objectout.writeObject(obj1);
        objectout.writeObject(obj2);

    }
}
