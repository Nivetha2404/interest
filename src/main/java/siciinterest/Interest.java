package siciinterest;

public class Interest {
		void SIinterest(int P,int R,int T) {
			int SI = (P*R*T) / 100;
		}
		void CIinterest(int P,int R,int T) {
			 double amount = P * Math.pow(1 + R / 100.0, T);
		     double CI = amount - P;
			
		}
	

}
