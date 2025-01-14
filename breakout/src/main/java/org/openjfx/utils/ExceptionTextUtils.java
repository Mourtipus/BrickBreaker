package org.openjfx.utils;


import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionTextUtils {
    public static <T extends Throwable> void assertExceptionWithMessage(
            Class<T> exceptionClass,
            String expectedMessage,
            Executable code) {
     //verifier que mon bout de code leve une certaine exception avec un certain message
        T exception = assertThrows(exceptionClass, code); //verification de la class de l'exception
        assertEquals(expectedMessage, exception.getMessage()); //verification du message d'erreur

    }
}