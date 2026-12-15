class ThreadDemo extends Thread {
    ThreadDemo(ThreadGroup tg,String name){
        super(tg,name);
    }
    public void run() {
        getThreadGroup().setMaxPriority(1);
        
          System.out.println("Thread Group :"+ getThreadGroup().getMaxPriority());
        //  This sets the maximum priority of the group "C2W" to 1.
        //  Meaning: Any thread created in this group can never have a priority greater than 1.
        //  (Even if you try to set it to 5 or 10 later, it will be capped at 1).

          System.out.println("Thread " + getPriority());

          // By default, when a thread is created, it inherits its parent thread’s priority
          // (usually 5 from the main thread).
          // BUT since group max priority is now 1, the thread’s priority is downgraded to 1.
    }
}
public class Quiz_22 {
    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("C2W");
        ThreadDemo td1 = new ThreadDemo(tg, "java");
        td1.start();
    }
}

        // setMaxPriority() affects only newly created threads in the group (or future priority changes).
        // It does not retroactively lower the priority of already created threads.
        // That’s why "java" thread still shows priority = 5, even though the group’s max is now 1.