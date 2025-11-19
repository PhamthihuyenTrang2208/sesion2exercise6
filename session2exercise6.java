import java.util.Scanner;
public class session2exercise6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  a ;
    do{
        System.out.println("Nhập vào một số nguyên ");
        if(!sc.hasNextInt()){System.out.println("Không hợp lệ, hãy nhập số nguyên");
            sc.nextLine();
        continue;}
        a=sc.nextInt();

        if (a<0){a=Math.abs(a);}
        int b=a;
        int length=String.valueOf(b).length();
        int[] digits= new int[length];
        int sum=0;
        for(int i=length-1;i>=0;i--){
            digits[i]=b%10;
            b=b/10;
            sum+=digits[i];
        }
        System.out.printf("Tổng các chữ số của %d là ",a);
        for(int i=0;i<digits.length-1;i++){
            System.out.print(digits[i]+"+");}
        for(int i=0;i<digits.length;i++){
            if(i==digits.length-1){  System.out.printf(digits[i]+"=%d%n",sum);}
        }
    }while(true);}}
