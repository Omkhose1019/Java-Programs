/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum = sum + arr[i][j];
            }
        }
        System.out.println(sum);

    }
}*/



/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = 0; j<arr[i].length;j++){
            sum = sum + arr[i][j];
        }
        System.out.println(sum);    
    }

    }
}*/


// program to print sum of odd rows in jagged array

/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = 0; j<arr[i].length;j++){
            sum = sum + arr[i][j];
        }
        System.out.println("SUM OF ELEMENTS IN ROW "+ i+" " + sum); 
        i = i + 1;   
    }

    }
}*/


/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = 0; j<arr[i].length;j++){
            sum = sum + arr[j][i];
        }
        System.out.println("SUM OF COLUMN NUMBER "+i+" "+sum);    
    }

    }
}*/


/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0; j<arr[i].length;j++){
            if(arr[i][j]%3==0){
            System.out.println(arr[i][j]);
        }
        }
    }

    }
}*/



/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0; j<arr[i].length;j++){
            if(i==j){
                System.out.println(arr[i][j]);
            }
        }
        
    }

    }
}*/



/*import java.io.*;
class jagged_array {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("ENTER ROW SIZE OF AN ARRAY :");
        int row_size = Integer.parseInt(br.readLine());

        int arr[][] = new int[row_size][];

        for (int i = 0; i < row_size; i++) {
            System.out.println("ENTER NUMBER OF COLUMNS IN PARTICULER ROW :" + i);
            arr[i] = new int[Integer.parseInt(br.readLine())];

        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = Integer.parseInt(br.readLine());

            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        int product = 1;
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0; j<arr[i].length;j++){
                if(i==j){
                    product = product * arr[i][j];

                }
        }
    }
        System.out.println(product);

    }
}*/


/*import java.util.Scanner;
class jagged_array{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int arr[][] = new int[2][];

    for(int i = 0;i<arr.length;i++){
        System.out.println("NUMBER OF ELEMENT IN ROW :"+ i);
        arr[i] = new int[sc.nextInt()];
    }

    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            arr[i][j] = sc.nextInt();
        }
    }

    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            System.out.print(" "+arr[i][j]);
        }
        System.out.println();
    }
    int product = 1;
    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            
            product = product * arr[i][j];
            j = j+1;
        }
    }
        System.out.println(product);

    }
}*/


import java.util.Scanner;
class jagged_array{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int arr[][] = new int[3][];

    for(int i = 0;i<arr.length;i++){
        System.out.println("NUMBER OF ELEMENT IN ROW :"+ i);
        arr[i] = new int[sc.nextInt()];
    }

    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            arr[i][j] = sc.nextInt();
        }
    }

    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            System.out.print(" "+arr[i][j]);
        }
        System.out.println();
    }
    
    for(int i = 0;i<arr.length;i++){
        for(int j = 0;j<arr[i].length;j++){
            System.out.println(arr[i][j]);
            j = j+1;       
        }
        System.out.println();
    }

    }
}