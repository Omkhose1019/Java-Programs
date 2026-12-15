// Even though the class name is hidden, 
// you can return an object reference (but only via an interface or superclass it implements):

interface I {
    void run();
}

class Test {
    I getObject() {
        class C implements I {
            public void run() {
                System.out.println("Hello from C");
            }
        }
        return new C();  // returning object, not the class name
    }

    public static void main(String[] args) {
        I obj = new Test().getObject();
        obj.run();  // works
    }
}

