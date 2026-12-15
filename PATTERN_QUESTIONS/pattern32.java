// 66 1A 66 1A 66 1A 66 1A 
// 66 1A 66 1A 66 1A 66 1A
// 66 1A 66 1A 66 1A 66 1A
// 66 1A 66 1A 66 1A 66 1A


public class pattern32 {

    public static void main(String[] args) {
        
        char ch = 'A';
        int num = 1;
        for(int i = 1;i<=4;i++){
            for(int j = 1;j<=4;j++){

                System.out.print(i + ch+" ");      // here ans is 66 66 66
                System.out.print(i+ ""+ ch+ " "); // we have to give string b/w to differentiate them
            }
            System.out.println();
            i=1;        // we can't write this because cond will never false 
        }
    }
}