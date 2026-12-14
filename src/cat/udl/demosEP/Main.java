package cat.udl.demosEP;

import cat.udl.demosEP.random.RandomIntf;
import cat.udl.demosEP.random.mocks.RandomCoincPINFECTDouble;
import cat.udl.demosEP.random.mocks.RandomMath;
import cat.udl.demosEP.random.mocks.RandomNotCoincPINFECTDouble;

import java.util.Scanner;

public class Main {
    public static void main (String [] args) {
        Cell c;
        char ch;
        String s = "123f";
        boolean hasInfectedNeighbour;
        RandomIntf random1 = new RandomMath();
        RandomIntf random2 = new RandomCoincPINFECTDouble();
        RandomIntf random3 = new RandomNotCoincPINFECTDouble();

        c = new Cell();

        // Definir un bucle on mostrar les diverses opcions i poder triar entre 3 classes dobles Random.
        do {
            System.out.println("Enter the value for hasInfectedNeighbour. Type 1 for TRUE; Any other character for FALSE ...");
            Scanner sc = new Scanner(System.in);
            hasInfectedNeighbour = (sc.next().charAt(0) == '1');
            System.out.println("MENU. Select one of the next options:");
            System.out.println();
            System.out.println("    1. Use java.util.Random");
            System.out.println("    2. Use a test double returning PINFECT");
            System.out.println("    3. Use a test double not returning PINFECT");
            System.out.println("    f. Finalize");
            System.out.println("        ... enter your selection: ");
            do {
                ch = sc.next().charAt(0);
                switch (ch) {
                    case '1':
                        c.setRandom(random1);
                        break;
                    case '2':
                        c.setRandom(random2);
                        break;
                    case '3':
                        c.setRandom(random3);
                        break;
                    case 'f':
                        break;
                    default:
                        System.out.println(" Selection ERROR; Try again... ");
                }
            } while (s.indexOf(ch) == -1);
            if (ch != 'f') {
                c.step(hasInfectedNeighbour);
                System.out.print("** New state for Cell: ");
                System.out.println(c.getState()); System.out.println();
            }
        } while (ch != 'f');
    }
}





