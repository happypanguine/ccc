import java.util.*;

public class CCC2025J2DonutShop{
	public static void main(String[] args){
  		Scanner in = new Scanner(System.in);
			int D = in.nextInt();
			int E = in.nextInt();
				for(int i=0; i<E; i++){
					String Symbol = in.next();
					int Q = in.nextInt();
					if(Symbol.equals("+")){
						D = D + Q;
					} else if(Symbol.equals("-")){
						D = D - Q;
					}
				}
				System.out.println(D);
	}
}