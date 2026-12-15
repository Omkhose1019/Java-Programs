class Demo extends RuntimeException{

    Demo(String str){
        super(str);     // if we also want to print message pass the message like this
    }
}

public class User_D_Ex7 {
    static void fun() {
        throw new Demo("Hello From Demo");

    }
    public static void main(String[] args) {
        fun();
    }
}

// Exception in thread "main" Demo: Hello From Demo
//         at User_D_Ex7.fun(User_D_Ex7.java:10)
//         at User_D_Ex7.main(User_D_Ex7.java:14)
