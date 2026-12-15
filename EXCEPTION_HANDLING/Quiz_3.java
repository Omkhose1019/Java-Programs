class NewException extends RuntimeException {
    NewException(String str){
        super(str);
    }
}
public class Quiz_3 {
    public static void main(String[] args) {
        
        String str = "CODERS";
        char[] chArr = str.toCharArray();
      
        // char[] chArr = {'C','O','D','E','R','S'}
        // It converts a String into a new character array (char[]).
       // Each character of the string becomes an element in the array.
       // The length of the array = length of the string.

       int i = 0;
       for(i=0;i<chArr.length;i++){
        System.out.println("\t" + chArr[i]);

       }
       if(i == chArr.length)    // here value of i will be 6
        throw new NewException("Failed o access element out of bounds ");
    }
}