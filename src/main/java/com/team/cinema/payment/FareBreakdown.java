package com.team.cinema.payment;

public class FareBreakdown {

    private final int adultTotal;
    private final int youthTotal;
    private final int seatSurcharge;
    private final int totalPrice;

    public FareBreakdown(
            int adultTotal,
            int youthTotal,
            int seatSurcharge
    ) {
        this.adultTotal = adultTotal;
        this.youthTotal = youthTotal;
        this.seatSurcharge = seatSurcharge;
        this.totalPrice = adultTotal + youthTotal + seatSurcharge;
    }

    public int getAdultTotal() {
        return adultTotal;
    }

    public int getYouthTotal() {
        return youthTotal;
    }

    public int getSeatSurcharge() {
        return seatSurcharge;
    }

    public int getTotalPrice() {
        return totalPrice;
    }
}