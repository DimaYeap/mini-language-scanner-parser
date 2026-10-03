package ScannerUndParser;


import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Aufruf: java ScannerUndParser.Main <eingabedatei>");
            System.exit(2);
        }

        String inputPath = args[0];
        LA.resetTokens();
        LA la = new LA(inputPath);
        String token;
        int i = 0;
        
        ParserM parserm = new ParserM(0, inputPath);
        ArrayList<String> TokenName = la.TokenName;
        ArrayList<Byte> TokenType = la.TokenType;
        Scanner input = new Scanner(System.in);
        System.out.println("1: Nur Lexikalische Analyse");
        System.out.println("2: Lexikalische Analyse und Parser");
        int Input = Integer.parseInt(input.nextLine());
        if (Input == 1) {
        	// Codeerzeugung Scanner
            while (true) {
                token = la.Nexttoken();
                System.out.println(token);
                System.out.println("\n" + la.CurrentState + "\n");

                if (token.equals("$")) {
                    break;
                }
            }

            for (int j = 0; j < TokenName.size(); j++) {
                System.out.println("\n" + j + " : " + TokenName.get(j) + "  " + TokenType.get(j)); 
            }
            
        } else if (Input == 2) {
            while (true) {
                token = la.Nexttoken();
                System.out.println(token);
                System.out.println(la.CurrentState);

                if (token.equals("$")) {
                    break;
                }
            }

            for (int j = 0; j < TokenName.size(); j++) {
                System.out.println(j + " : " + TokenName.get(j) + "  " + TokenType.get(j));
            }
            if (parserm.EXPRESSION(0)) {
            	
                System.out.println("\n => Die Anzahl der verwendeten Klammern ist korrekt \n \n => Keller ist leer und Automat ist Endzustand \n ");
                for (int j = 0; j < parserm.Childname.size(); j++) {
                    for (int k = 0; k < parserm.Chilnummer.get(j); k++) {
                        System.out.print("\t");
                    }
                    System.out.println(parserm.Childname.get(j));
                }
            
            }else {
            	System.err.println("\nEin Fehrler aufgetreten ! BITTE KORRIGIERE ES ! \n\n\n\n  " ) ;
            }
    }
}
}
