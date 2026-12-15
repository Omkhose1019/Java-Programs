import java.util.*;
class Demo {
    int x;
    Demo(int x) {
        this.x = x;
    }
    public String toString() {
       
       return Print() + "";
        
    }
    int Print() {
        return x;
    }
}
public class Enumaration1 {
  public static void main(String[] args) {
    
    Vector<Demo> v = new Vector<Demo>();

    v.addElement(new Demo(10));
    v.addElement(new Demo(20));
    v.addElement(new Demo(30));
    v.addElement(new Demo(40));
    v.addElement(new Demo(50));

    // v.addElement("Shashi");     //  error: incompatible types: String cannot be converted to Demo
    // v.addElement(10);           // error for this Integer and Demo are siblings 

    // v.addElement(10,"Shashi");    required and found wali error 
    System.out.println(v.toString());   // [10, 20, 30, 40, 50]
    System.out.println(v);              // [10, 20, 30, 40, 50]
    // whenever you print object by default call to toString method

    Enumeration num = v.elements();
    while(num.hasMoreElements()){
        System.out.println(num.nextElement());
    }
  }
}

    // [Demo@7e9e5f8a, Demo@8bcc55f, Demo@58644d46, Demo@14dad5dc, Demo@18b4aac2]
    // without ovverriding toString method ans is above



    //  2. Where is Vector stored?
    //  When you do:
    //  Vector<Demo> v = new Vector<Demo>();
    //  The reference variable v is stored in the stack frame of main().
    //  The Vector object itself is also created in the Heap.
    //  Internally, Vector maintains an Object[] array inside it to hold references to elements:
    //  Object[] elementData;
    //  So when you addElement(new Demo(10)), the Vector stores the reference (like 0x101) to the object inside this array — not a copy of the object.

/* 
    ┌───────────────┐
│   Stack       │
│───────────────│
│ v ─┐          │
└────┼──────────┘
     │ (ref to Vector object in Heap)
     ▼
┌───────────────────────────────┐
│           Heap                │
│  ┌─────────────────────────┐ │
│  │  Vector object (v)      │ │
│  │ elementData[]           │ │
│  │  ┌────┬────┬────┬────┬────┐ │
│  │  │0x101│0x102│0x103│0x104│0x105│ 
│  │  └────┴────┴────┴────┴────┘ │
│  └─────────────────────────┘ │
│                              │
│  ┌───────────────┐           │
│  │ Demo@0x101   │ x=10 │
│  └───────────────┘           │
│  ┌───────────────┐           │
│  │ Demo@0x102   │ x=20 │
│  └───────────────┘           │
│  ... and so on ...           │
└───────────────────────────────┘

*/