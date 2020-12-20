package cat.udl.demosEP;

import cat.udl.demosEP.random.RandomIntf;
import cat.udl.demosEP.random.mocks.RandomNotCoincPBurnNotCoincPGROWDouble;

public class Main {
    public static void main (String [] args) {
        Cell c;
        RandomIntf random = new RandomNotCoincPBurnNotCoincPGROWDouble();

        c = new Cell();

        // Definir un bucle on mostrar les diverses opcions i poder triar entre 5 classes Random.
        // Ja dins del bucle fer el setRandom i la resta tal qual ho tinc.


        c.setRandom(random);

        c.step(false);
        System.out.println(random.nextPBURN());
        System.out.println(random.nextPGROWTH());
        System.out.println(c.getState());

        // Una altra és treballar amb una cuadricula i no haver de passar un boolea a step
        // En aquest cas caldria volcar tota la quadricula i demanar sobre quina cella fer step
    }
}
