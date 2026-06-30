import java.util.Scanner;
public class DecodeLabs_Java_P2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n,marks;
        double total=0,per;
        System.out.println("Enter number of subjects:");
        n=sc.nextInt();
        while(n<=0){
            System.out.println("Invalid!Number of subjects must be greater than 0.");
            System.out.println("Enter again:");
            n=sc.nextInt();
        }
        for(int i=1;i<=n;i++){
            System.out.println("Enter marks for Subject "+i+"(0-100):");
            marks=sc.nextInt();
            while(marks<0 || marks>100){
                System.out.println("Invalid marks!Please enter marks between 0 and 100.");
                System.out.println("Enter again:");
                marks=sc.nextInt();
            }
            total+=marks;
        }
        per=(double)total/n;
        String grade;
        if(per>=90){
            grade="A";
        }
        else if(per>=80){
            grade="B";
        }
        else if(per>=70){
            grade="C";
        }
        else if(per>=60){
            grade="D";
        }
        else{
            grade="F";
        }
        String status;
        if(per>=40){
            status="PASS";
        }
        else{
            status="FAIL";
        }
        System.out.println("---------------RESULTS----------------");
        System.out.println("Total marks: "+total);
        System.out.printf("Percentage:%.2f%%",per);
        System.out.println();
        System.out.println("Grade: "+grade);
        System.out.println("Status: "+status);
        System.out.println("--------------------------------------");
        sc.close();
    }
}