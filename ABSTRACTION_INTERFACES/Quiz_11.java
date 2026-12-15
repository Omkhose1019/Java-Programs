abstract class A{

        public A() {

                method1();
        }
        static {

                method1();
        }
        abstract void method1();
}

// non static method method1 cannot be referenced from static context 