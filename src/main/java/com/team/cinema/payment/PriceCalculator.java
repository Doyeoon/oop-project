package com.team.cinema.payment;

import java.util.HashMap;
import java.util.Map;

public class PriceCalculator {

    private record PriceKey(
            AudienceType audienceType,
            DayType dayType,
            TimeType timeType,
            TheaterType theaterType
    ) {}

    private final Map<PriceKey, Integer> priceTable = new HashMap<>();

    public PriceCalculator() {
        initializePriceTable();
    }

    private void initializePriceTable() {

        // 평일 모닝
        setPrice(AudienceType.ADULT, DayType.WEEKDAY,
                TimeType.MORNING, TheaterType.NORMAL_2D, 10000);

        setPrice(AudienceType.YOUTH, DayType.WEEKDAY,
                TimeType.MORNING, TheaterType.NORMAL_2D, 9000);

        // 평일 일반
        setPrice(AudienceType.ADULT, DayType.WEEKDAY,
                TimeType.NORMAL, TheaterType.NORMAL_2D, 14000);

        setPrice(AudienceType.YOUTH, DayType.WEEKDAY,
                TimeType.NORMAL, TheaterType.NORMAL_2D, 12000);

        // 주말 모닝
        setPrice(AudienceType.ADULT, DayType.WEEKEND,
                TimeType.MORNING, TheaterType.NORMAL_2D, 11000);

        setPrice(AudienceType.YOUTH, DayType.WEEKEND,
                TimeType.MORNING, TheaterType.NORMAL_2D, 9000);

        // 주말 일반
        setPrice(AudienceType.ADULT, DayType.WEEKEND,
                TimeType.NORMAL, TheaterType.NORMAL_2D, 15000);

        setPrice(AudienceType.YOUTH, DayType.WEEKEND,
                TimeType.NORMAL, TheaterType.NORMAL_2D, 13000);
    }

    private void setPrice(
            AudienceType audienceType,
            DayType dayType,
            TimeType timeType,
            TheaterType theaterType,
            int price
    ) {
        PriceKey key = new PriceKey(
                audienceType, dayType, timeType, theaterType
        );

        priceTable.put(key, price);
    }

    public int getTicketPrice(
            AudienceType audienceType,
            DayType dayType,
            TimeType timeType,
            TheaterType theaterType
    ) {
        PriceKey key = new PriceKey(
                audienceType, dayType, timeType, theaterType
        );

        Integer price = priceTable.get(key);

        if (price == null) {
            throw new IllegalArgumentException("등록되지 않은 요금 조건입니다.");
        }

        return price;
    }

    public FareBreakdown calculateTotalPrice(
            int adultCount,
            int youthCount,
            DayType dayType,
            TimeType timeType,
            TheaterType theaterType,
            int seatSurcharge
    ) {

        if (adultCount < 0 || youthCount < 0) {
            throw new IllegalArgumentException("인원수는 음수일 수 없습니다.");
        }

        if (adultCount + youthCount == 0) {
            throw new IllegalArgumentException("최소 한 명 이상 선택해야 합니다.");
        }

        if (seatSurcharge < 0) {
            throw new IllegalArgumentException("좌석 추가금은 음수일 수 없습니다.");
        }

        int adultPrice = getTicketPrice(
                AudienceType.ADULT, dayType, timeType, theaterType
        );

        int youthPrice = getTicketPrice(
                AudienceType.YOUTH, dayType, timeType, theaterType
        );

        int adultTotal = adultPrice * adultCount;
        int youthTotal = youthPrice * youthCount;

        return new FareBreakdown(
                adultTotal, youthTotal, seatSurcharge
        );
    }
}