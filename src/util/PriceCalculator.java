package util;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class PriceCalculator {

    public double applyWeekendPricing(double amount) {

        DayOfWeek day = LocalDate.now().getDayOfWeek();

        if (day == DayOfWeek.SATURDAY ||
            day == DayOfWeek.SUNDAY) {

            amount += amount * 0.20;
        }

        return amount;
    }

    public double applyCoupon(double amount, String couponCode) {

        if (couponCode.equalsIgnoreCase("WELCOME10")) {
            amount -= amount * 0.10;
        } else if (couponCode.equalsIgnoreCase("MOVIE20")) {
            amount -= amount * 0.20;
        }

        return amount;
    }
}