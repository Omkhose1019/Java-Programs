// Syntax for Anonymous inner class 

class Parent {
    void Marry() {
        System.out.println("sara");
    }
}

class anonymous1 {
    public static void main(String[] args) {
        Parent obj = new Parent() {

            // ANONYMOUS INNER CLASS NAME : anonymous1$1 & Parent class : is Parent
            // anonymous class don't have constructor
        };
        
        Parent obj1 = new Parent() {

            // ANONYMOUS INNER CLASS NAME : anonymous1$2 & Parent class : is Parent

        };
    }
}

// Bytecode for Anonymous inner class : anonymous1$1

/*Compiled from "11.java"
class anonymous1$1 extends Parent {
  anonymous1$1();
    Code:
       0: aload_0
       1: invokespecial #1           // Method Parent."<init>":()V   ( here we can see parent is parent class )
       4: return
} */