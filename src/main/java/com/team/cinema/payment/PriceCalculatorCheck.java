package com.team.cinema.payment;

public class PriceCalculatorCheck {

    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();

        FareBreakdown fare = calculator.calculateTotalPrice(2, 1, DayType.WEEKDAY,
                TimeType.NORMAL, TheaterType.NORMAL_2D,3000);
        System.out.println("성인 결제 금액: " + fare.getAdultTotal() + "원");
        System.out.println("청소년 결제 금액: " + fare.getYouthTotal() + "원");
        System.out.println("좌석 추가 금액: " + fare.getSeatSurcharge() + "원");
        System.out.println("총 결제 금액: " + fare.getTotalPrice() + "원");

        // 잘못된 인원수 입력 테스트
        try {
            calculator.calculateTotalPrice(
                    -1, 1,
                    DayType.WEEKDAY,
                    TimeType.NORMAL,
                    TheaterType.NORMAL_2D,
                    0
            );
        } catch (IllegalArgumentException e) {
            System.out.println("입력 검증 성공: " + e.getMessage());
        }

    }
}
