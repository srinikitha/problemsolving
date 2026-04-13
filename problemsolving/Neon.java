package problemsolving;

public class Neon {

	public static void main(String[] args) {
		int num=9;
		int temp=num;
		int square=num*num;
		int sum=0;
		while(square!=0) {
			sum=square%10+sum;
			square/=10;
			
		}
		System.out.println((temp==sum)?"Neon":"!Neon");
	}

}
