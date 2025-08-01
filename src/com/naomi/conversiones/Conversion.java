package com.naomi.conversiones;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Conversion {
    private final String base_code;
    private final String target_code;
    private final double amount;
    private final double conversion_rate;
    private final double conversion_result;
    private final LocalDateTime conversion_date;

    public Conversion (Moneda moneda, double amount) {
        this.base_code = moneda.base_code();
        this.target_code = moneda.target_code();
        this.conversion_rate = moneda.conversion_rate();
        this.conversion_result = moneda.conversion_result();
        this.amount = amount;
        this.conversion_date = LocalDateTime.now();
    }

    public String historial(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "<" + conversion_date.format(formatter) + "> " +
                amount + "[" + base_code + "] -> " +
            conversion_result + "[" + target_code +
            "] (conversion rate: " + conversion_rate + ").";
    }

    @Override
    public String toString() {
        return "El valor " + amount + " [" + base_code + "] corresponde al valor final de: " +
                conversion_result + " [" + target_code + "].";
    }
}
