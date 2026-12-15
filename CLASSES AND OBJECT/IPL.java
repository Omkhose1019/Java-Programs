/*class IPL{
    static void gun(){
        System.out.println("in gun");
    }
    void fun(){
        System.out.println("in fun");
    }
    public static void main(String[] args) {
        IPL.gun();
    }
}*/

class IPL{
    void gun(){
        System.out.println("gun");          // error main method not found define main method as ...p s v m(str[] args)
    }
    void main(){
        System.out.println("main");         // error main method not found define main method as ...p s v m(str[] args)
    }
    void main(String[] args){
        System.out.println("main");

    }
}