package problemsolving;

public class Ugly {
	
	public static boolean isUgly(int num) {
		if(num<=0) return false;
		while(num%2==0) {
			num=num/2;
		}
			while(num%3==0) {
				num=num/3;
			}
				while(num%5==0) {
					num=num/5;
					}
				return num==1;
	}
	public static void main(String[] args) {
		int num=14;
		if(isUgly(num)) {
			System.out.println("Ugly");
		}else {
			System.out.println("not Ugly");
	}

}
}
