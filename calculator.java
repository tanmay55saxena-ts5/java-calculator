import java.util.Scanner;

public class calculator{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int i;
        for(i=0; i<=100; i++){

        System.out.print("first no.= ");
        int a = sc.nextInt();

        System.out.print("operator(+,-,*,/) = ");
        char c = sc.next().charAt(0);

        System.out.print("second no.= ");
        int b = sc.nextInt();

        int result;

        if (c=='+'){
            result = a+b;
        }
        else if(c=='-'){
            result = a-b;
        }
        else if(c=='*'){
            result = a*b;
        }
        else if(c=='/'){
            result = a/b;
        }
else{
    System.out.println("invalid operator");
    return;
}  
    System.out.println("result = "+result);

    System.out.println("do you want to calculate again?(y or Y for yes / n or N for no):");
    char choice = sc.next().charAt(0);

    if(choice == 'n' || choice == 'N')
    {
        System.out.println("thankyou for calculating.....");
        break;
    }
    }
    sc.close();
}
}