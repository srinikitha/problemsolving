package problemsolving;

public class Cube {
	public int getCube(int base,int exp) {
		int power=1;
		for(int i=1;i<=exp;i++) {
			power=power*base;
		}return power;
	}

	public static void main(String[] args) {
		Cube obj=new Cube();
		System.out.println(obj.getCube(2, 3));

	}

}
