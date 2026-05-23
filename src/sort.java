import java.util.Arrays;
import java.util.Scanner;

public class sort{
    public static void main(String[] arg){

        Scanner sc = new Scanner(System.in);

        //Input example: "2,4,7,1,53,64,23,546,785"
        System.out.println("Input the values you want to sort, as String.");
        String values = sc.nextLine();

        //Devide by ", "
        String[] parts = values.split(",");

        //Make int array
        int[] arr = new int[parts.length];

        for(int i = 0 ; i < parts.length ; i++){
            arr[i] = Integer.parseInt(parts[i]);
        }

        //=====Sort option check=====
        System.out.println("Sort by Ascending order? Y/N");
        boolean isAscending = sc.nextLine().equalsIgnoreCase("Y");

        sortArray(arr, isAscending);
        

        //===== Comma check =====
        System.out.println("Use comma in output? Y/N");
        boolean useComma = sc.nextLine().equalsIgnoreCase("Y");
        
        //===== Space check =====
        System.out.println("Use space in output? Y/N");
        boolean useSpace = sc.nextLine().equalsIgnoreCase("Y");

       String delimiter = DelimiterBuilder(useComma, useSpace);

       String formatedOutput = formatArray(arr, delimiter);

       System.out.println(formatedOutput);
    }


    //===== sort =====
    public static void sortArray(int[] arr, boolean isAscending){
        Arrays.sort(arr);

        if(!isAscending){
            for (int i = 0; i < arr.length / 2; i++) {

                int temp = arr[i];

                arr[i] = arr[arr.length - 1 - i];

                arr[arr.length - 1 - i] = temp;
            }
        }
    }


    //===== Make delimiter =====
    public static String DelimiterBuilder(boolean useComma, boolean useSpace){
        String delimiter = "";

        if(useComma){
            delimiter += ",";
        }

        if(useSpace){
            delimiter += " ";
        }

        return delimiter;
    }


    //===== output =====
    public static String formatArray(int[] arr, String delimiter){
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < arr.length; i++){
            sb.append(arr[i]);

            if(i < arr.length - 1){
                sb.append(delimiter);
            }
        }

        return sb.toString();
    }
}