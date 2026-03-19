import java.util.Scanner;

public class Klasse {
	
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
	int Laufzeit;
	double Anlagebetrag;
	int Auswahl;
		
	System.out.println("Geben sie Laufzeit an");
	
	Laufzeit = scanner.nextInt();
	
	System.out.println("Geben sie Anlagebetrag an");
	
	Anlagebetrag = scanner.nextDouble();
	
	System.out.println(" --------------------------------------------------------------------\r\n"
			+ "1 1,5 % Verzinsung ohne Bonuszahlung\r\n"
			+ "2 0,7 % Verzinsung mit 15 Euro Bonuszahlung\r\n"
			+ "3 0,4 % Verzinsung mit 20 Euro Bonuszahlung\r\n"
			+ "4 0,1 % Verzinsung mit 50 Euro Bonuszahlung\r\n"
			+ "5 Fertig\r\n"
			+ "--------------------------------------------------------------------");
	
	do {
		System.out.println("wählen sie Option von 1-5 aus");
		
		Auswahl =scanner.nextInt();
	}while (Auswahl <1 || Auswahl >5);
	

	
			double zinsen = 0;
			int bonus = 0;
			
			switch(Auswahl) {
			
			
			case 1: zinsen = 1.5; break;
			case 2: zinsen = 0.7; bonus += 15; break;
			case 3: zinsen = 0.4; bonus += 20; break;
			case 4: zinsen = 0.1; bonus += 50; break;
			
			default: System.out.println("Fertig"); break;
			}
			if(zinsen>0)
			
			System.out.println("ihr Vermögen nach " + Laufzeit+ " Jahren liegt bei "+ berechneGuthaben(zinsen, bonus, Anlagebetrag, Laufzeit));

			}
			
			
			public static double berechneGuthaben(double zinsen, int bonus, double Anlagebetrag, double Laufzeit) {
				
				double guthaben = Anlagebetrag;
				
				for(int i = 0; i< Laufzeit; i++)
					guthaben += guthaben * zinsen/100 + bonus;
					return guthaben;
				
				

			
			
			
			
	
	
	
		 	}
	
	
		}





















