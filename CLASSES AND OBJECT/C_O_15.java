class Demo{
    Demo(Object obj){
        System.out.println(obj);
    }
}
public class C_O_15 {
    public static void main(String[] args) {
        
        Demo obj;
        Demo obj1 = new Demo(obj);          // compile-time 
        Demo obj12 = new Demo(obj1);

    }
}
