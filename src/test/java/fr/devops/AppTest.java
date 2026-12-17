
package fr.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testerObtenirMessage() {
        String resultat = App.obtenirMessage();

        assertEquals(
            "Bonjour Jenkins ! Mon premier build Maven fonctionne.",
            resultat
        );
    }
}
