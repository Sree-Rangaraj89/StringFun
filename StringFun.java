import java.util.Scanner;

class StringFun {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of characters : ");
        int n = scn.nextInt();

        System.out.print("Enter the String : ");
        scn.nextLine();
        String original = scn.nextLine();

        System.out.println("Original String: " + original);

        String reverse = new StringBuilder(original).reverse().toString();

        System.out.println("Everse String : " + reverse);

        System.out.println("Concatenated String : " + original + " <--> " + reverse);

        System.out.println("Enter numerical value : ");
        int option;
        option = scn.nextInt();
        System.out.println("Enter 1st string : ");
        String string1 = scn.nextLine();
        System.out.println("Enter 2nd string : ");      
        String string2 = scn.nextLine();
    }    
}
