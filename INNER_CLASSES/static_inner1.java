class Outer {
    
    int x = 10;
    static void Fun() {
        System.out.println("In fun Outer");
    }
    static class Inner {
        
        int x = 20;
        static void Fun() {
            System.out.println("In fun Inner");
        }
        public static void main(String[] args) {
           
            Outer obj = new Outer();
            System.out.println(obj.x);
            Outer.Fun();
          
           Inner obj1 = new Inner();
           System.out.println(obj1.x);
           Fun();
        }
    }
}
