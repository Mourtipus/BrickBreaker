package org.openjfx.level;


import static org.openjfx.utils.ExceptionTextUtils.assertExceptionWithMessage;

import org.junit.jupiter.api.Test;
import org.openjfx.level.LevelFromFile;
import org.openjfx.utils.InvalidFormatException;

public class LevelFromFileTest {
    //chaine nulle
    String s1 = null;

    // chaine vide
    String s2 = "";

    //chaine contenant uniquement des espaces
    String s3 = "  ";

    //char 'A' non reconnu
    String s4 = "000000000000\n" +
            "000000000000\n" +
            "000000A00000\n" +
            "000000000000\n" +
            "000000000000";

    //char non reconnus
    String s5= "bonjour";

    //13 colonnes
    String s6 ="0000000000000\n" +
            "0000000000000\n" +
            "0000000000000\n" +
            "0000000000000\n" +
            "0000000000000";

    //13 colonnes
    String s7 ="0000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000";

    //13 colonnes
    String s8 ="000000000000\n" +
            "0000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000";

    //15 lignes
    String s9 ="000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000\n" +
            "000000000000";

    //longueur des lignes non uniforme
    String s10 = "000000000000\n" +
            "000000\n" +
            "000000000000\n" +
            "000000000000";




    @Test
    public void verifyString(){
        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Le fichier est vide ou null",
                () -> new LevelFromFile(s1)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Le fichier est vide ou null",
                () -> new LevelFromFile(s2)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Le fichier est vide ou null",
                () -> new LevelFromFile(s3)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Le fichier contient des caractères que nous ne reconnaissons pas",
                () -> new LevelFromFile(s4)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Le fichier contient des caractères que nous ne reconnaissons pas",
                () -> new LevelFromFile(s5)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Il est interdit de construire plus de 12 colonnes",
                () -> new LevelFromFile(s6)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Il est interdit de construire plus de 12 colonnes",
                () -> new LevelFromFile(s7)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Il est interdit de construire plus de 12 colonnes",
                () -> new LevelFromFile(s8)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Il est interdit de construire plus de 14 lignes",
                () -> new LevelFromFile(s9)
        );

        assertExceptionWithMessage(
                InvalidFormatException.class,
                "Il faut que toutes les lignes soient de la même longueur",
                () -> new LevelFromFile(s10)
        );
    }

}
