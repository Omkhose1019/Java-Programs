public class RunTime2 {
    
    int x = 10;
    int y = 20;

    public static void main(String[] args) {

        RunTime2 obj = new RunTime2();
        System.out.println(obj.y);

        obj = null;

        System.out.println(obj.y);
    }
}

// Exception in thread "main" java.lang.NullPointerException: Cannot read field "y" because "<local1>" is null

