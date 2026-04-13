package problemsolving;

public class Palindrome {
public boolean Result(int num) {
	int temp=num;
	int rev=0;
	while(num!=0) {
	 rev=num%10+rev*10;
		num/=10;
	}return temp==rev;
}
	public static void main(String[] args) {
		Palindrome obj=new Palindrome();
		System.out.println(obj.Result(1002));
	}

}
