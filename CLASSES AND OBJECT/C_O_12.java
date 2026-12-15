public class C_O_12 {
    static int count = 0;
    void fun(C_O_12 newObj) {
        count++;
        System.out.println(count);
       // this.main("om");                   // wrong  here your passind only string not string array
       if(count < 3){
        System.out.println(count);
            this.main(new String[]{"om"});  // now correct
       }
    }
    public static void main(String[] args) {
        
        C_O_12 obj = new C_O_12();
        obj.fun(obj);
        System.out.println("HEllo World");
        System.out.println("From India");
    }
}
