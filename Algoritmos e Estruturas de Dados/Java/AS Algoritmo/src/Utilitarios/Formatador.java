package Utilitarios;

import java.text.NumberFormat;
import java.util.Locale;

public class Formatador {

    public static String moeda(double valor) {
        return NumberFormat.getCurrencyInstance(
                new Locale("pt", "BR")
        ).format(valor);
    }
}
