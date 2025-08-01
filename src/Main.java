import com.naomi.conversiones.GeneradorJson;
import com.naomi.gui.InterfazGui;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        // Para generar el archivo monedas.json
//        new GeneradorJson().guardarArchivoMonedas("USD");

        new InterfazGui().mostrarInterfaz();
    }
}
