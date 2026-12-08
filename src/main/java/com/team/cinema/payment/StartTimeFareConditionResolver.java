package com.team.cinema.payment;

import com.team.cinema.seat.domain.Screening;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 상영 시작 시각으로 요금 조건을 정한다.
 * - 토/일 → WEEKEND, 그 외 → WEEKDAY (공휴일은 아직 반영하지 않음)
 * - 10시 이전 시작 → MORNING, 그 외 → NORMAL
 * - 상영관 종류: Screening 에 정보가 없어 NORMAL_2D 로 고정 (영화 파트와 합칠 때 교체)
 */
@Component
public class StartTimeFareConditionResolver implements FareConditionResolver {
    private static final LocalTime MORNING_END = LocalTime.of(10, 0);

    @Override
    public FareConditions resolve(Screening screening) {
        LocalDateTime start = screening.getStartTime();
        DayOfWeek day = start.getDayOfWeek();
        DayType dayType = (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY)
                ? DayType.WEEKEND : DayType.WEEKDAY;
        TimeType timeType = start.toLocalTime().isBefore(MORNING_END) ? TimeType.MORNING : TimeType.NORMAL;
        return new FareConditions(dayType, timeType, TheaterType.NORMAL_2D);
    }
}
