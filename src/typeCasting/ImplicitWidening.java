package typeCasting;

public class ImplicitWidening {

	public static void main(String[] args) {
	byte a=100;
	float b=a;
	System.out.println(b);
	short c=500;
	double d=c;
	System.out.println(d);
	double e=25.5f;
	System.out.println(e);

	}

}
