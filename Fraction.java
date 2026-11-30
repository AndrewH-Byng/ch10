import java.util.Random;
public class Fraction {

	// instance varialbe (attribute or fields)
	private int numerator, denominator; 
	// constructors 
	
	Random rand = new Random();
	
	public Fraction () {// default constructor
		numerator = (int) rand.nextInt(10);
		denominator = (int) rand.nextInt(9) + 1;
	} 
	
	public Fraction (int n, int d ) { // parameterized constructor
		numerator = n;
		setDenom(d);
	}
	
	public Fraction (String s){
		for (int i = 0; i < s.length(); i++){
			if (s.substring(i,i+1).equals("/")){
				numerator = Integer.parseInt( s.substring(0,i) );
				setDenom(Integer.parseInt(s.substring(i+1)));
			}
		}
	}
	
	public Fraction (Fraction f){
		numerator = f.numerator;
		denominator = f.denominator;
	}
	// behavior methods (accessor, mutator, helper)
	public int getNum(){ // accessor method
		return numerator;
}

	public int getDenom(){ // accessor method
		return denominator;
	}
	
	public String toString(){
		return numerator + "/" + denominator;
	}
	
	public double toDouble(){
		return numerator*1.0 /denominator;
	}
	
	
	//Mutator Methods
	
	public void increaseNum(){
		numerator++;
	}
	public void increaseDenom(){
		denominator++;
	}
	
	
	public void setNum ( int n ){
		numerator = n;
	}
	public void setDenom(int d){
			if (d != 0) {
			denominator = d;
		}else{
			denominator = 1;
			System.out.println("Error: denominator cannot be zero");
		}
}
	public static Fraction mult (Fraction a, Fraction b){
		int n = a.getNum() * b.getNum();
		int d = a.getDenom() * b.getDenom();
		Fraction answer = new Fraction (n,d);
		return answer;
	} 
	public static Fraction divide ( Fraction a, Fraction b){
		Fraction flipped = new Fraction(b.getDenom(), b.getNum());
		return mult(a, flipped);
	}
	public static Fraction add (Fraction a, Fraction b){
		int n = a.getNum() * b.getDenom() + b.getNum() * a.getDenom();
		int d = a.getDenom()*b.getDenom();
		Fraction ans = new Fraction(n,d);
		ans.reduce();
		return ans;
	}
	
	public static Fraction subtract ( Fraction a, Fraction b){
		int n = a.getNum() * b.getDenom() - b.getNum() * a.getDenom();
		int d = a.getDenom() * b.getDenom();
		Fraction ans = new Fraction(n,d);
		ans.reduce();
		return ans; 
	}
	
	public void reduce(){
		if (numerator == 0){
			denominator = 1;
			return;
		}
	
	int g = gcf(numerator, denominator);
	numerator = numerator / g;
	denominator = denominator / g;
	if (denominator < 0){
		numerator = -numerator;
		denominator	= -denominator;
	}
}
	private static int gcf(int a, int b){
		a = Math.abs(a);
		b = Math.abs(b);
		while (a != b){
			if (a>b){
				a = a-b;
			}else{
				b=b-a;
			}
		}
			return a;
}
}
