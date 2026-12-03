package datastore;

import org.w3c.dom.xpath.XPathResult;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class TimeTest {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        System.out.println(now);
        now.plusDays(5);
        now.plusWeeks(2);
        now.plusMonths(1);
        now.plusYears(3);
        now.plus(3, ChronoUnit.YEARS);
        now.minusDays(5);

        LocalDate newYears = LocalDate.of(2020, 1, 1);
        System.out.println(newYears.getDayOfWeek());

//        newYears.datesUntil(LocalDate.now())
//                .forEach(System.out::println);
        newYears.datesUntil(LocalDate.now(), Period.ofMonths(2));
        newYears.datesUntil(LocalDate.now(), Period.ofDays(150));
        List<LocalDate> leapYears = LocalDate.now()
                .datesUntil(LocalDate.now().plusYears(10), Period.ofYears(1))
                .filter(LocalDate::isLeapYear)
                .collect(Collectors.toList());
        System.out.println(leapYears);

        LocalTime timeNow = LocalTime.now();
        LocalTime lt1 = LocalTime.of(10, 30);
        LocalTime lt2 = LocalTime.of(10, 31);
        LocalDate d1 = LocalDate.of(2000, 1, 1);
        LocalDate d2 = LocalDate.of(2000, 1, 2);
        System.out.println(d1.equals(d2));
        System.out.println(d1.compareTo(d2));

        LocalDateTime ldt1 = LocalDateTime.of(d1, lt1);
        LocalDateTime ldt2 = LocalDateTime.of(d1, lt1.plusNanos(1));
        System.out.println(ldt1.equals(ldt2));
        System.out.println(ldt1.toLocalDate() + " " + ldt1.toLocalTime());
        System.out.println(Instant.now());

        Instant i1 = ldt1.toInstant(ZoneOffset.UTC);
        Instant i2 = ldt2.atZone(ZoneId.of("America/Chicago")).toInstant();
        long seconds = i1.getEpochSecond();

        LocalDate d3 = LocalDate.of(2000, 1, 1);
        LocalDate d4 = LocalDate.of(2002, 6, 10);
        System.out.println(Period.between(d3, d4));
        Period diff = Period.between(d3, d4);
        System.out.printf("The difference is %d years, %d months, %d days%n",
                diff.getYears(), diff.getMonths(), diff.getDays());

        LocalTime t1 = LocalTime.of(10, 30);
        LocalTime t2 = LocalTime.of(13, 57, 39);
        Duration duration = Duration.between(t1, t2);

        ZonedDateTime zdt = ZonedDateTime.of(ldt1, ZoneId.systemDefault());
        System.out.println(zdt);
        ZonedDateTime zdt2 = ZonedDateTime.of(ldt1, ZoneId.of("-5"));

        LocalDateTime christmas = LocalDateTime.of(2021, 12, 25, 12, 0);
        ZonedDateTime zXmas = ZonedDateTime.of(christmas, ZoneId.of("-8"));
        System.out.println(zXmas.withZoneSameInstant(ZoneId.of("+0")));

        ZoneId la = ZoneId.of("America/Los_Angeles");
        ZonedDateTime.of(LocalDateTime.of(2021, 12, 25, 12, 0), la)
                .withZoneSameInstant(ZoneOffset.UTC);
        ZonedDateTime.of(LocalDateTime.of(2021, 7, 4, 12, 0), la)
                .withZoneSameInstant(ZoneOffset.UTC);

        d3.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        d3.with(TemporalAdjusters.lastDayOfYear()).getDayOfWeek();
        LocalDate d5 = LocalDate.of(2000, 1, 1);
        LocalDate d6 = d5.withMonth(3).withDayOfMonth(15);
        System.out.println(d5);
        System.out.println(d6);

        //Exercise 2.1 on Letftovers
        LocalDate myBirth = LocalDate.of(1996, 1, 27);
        System.out.println(myBirth.getDayOfWeek());
        LocalDate now1 = LocalDate.now();
        System.out.println(Period.between(myBirth, now1));

        //Exercise 2.2 om Leftovers
        now1.datesUntil(now1.plusMonths(2).plusDays(1))
                .filter(day -> day.getDayOfWeek() == DayOfWeek.FRIDAY)
                .forEach(System.out::println);

        //Exercise 2.3 on Leftovers
        System.out.println("Exercise 2.3 on Leftovers");
        now1.datesUntil(now1.plusYears(5).plusDays(1))
                .filter(day -> day.getDayOfWeek() == DayOfWeek.FRIDAY)
                .filter(day -> day.getDayOfMonth() == 13)
                .forEach(System.out::println);
        //The second solution
        LocalDate thirteen = now1.getDayOfMonth() <= 13
                ? now1.withDayOfMonth(13)
                : now1.plusMonths(1).withDayOfMonth(13);
        thirteen.datesUntil(now1.plusYears(5).plusDays(1), Period.ofMonths(1))
                .filter(day -> day.getDayOfWeek() == DayOfWeek.FRIDAY)
                .forEach(System.out::println);

        //Exercise 2.4 on Leftovers
        LocalDateTime locdatet1 = LocalDateTime.of(2026, 11, 12, 1, 0);
        LocalDateTime locdatet2 = LocalDateTime.of(2026, 11, 12, 1, 1);
        System.out.println(locdatet1.equals(locdatet2));
        System.out.println(locdatet1.toLocalDate().equals(locdatet2.toLocalDate()));

        //Exercise 2.5 on Leftovers
        LocalTime time1 = LocalTime.of(8, 45);
        LocalTime time2 = LocalTime.of(17, 20);
        Duration duration1 = Duration.between(time1, time2);
        System.out.println(duration1);
        System.out.println(duration1.toMinutes() + " " + duration1.toMinutesPart());

        //Exercise 2.6 on Leftovers
        ZoneId ny = ZoneId.of("America/New_York");
        ZoneId london = ZoneId.of("Europe/London");
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZoneId sydney = ZoneId.of("Australia/Sydney");
        ZonedDateTime zdt1 = ZonedDateTime.of(LocalDateTime.of(2027, 3, 15, 9, 0), ny);
        ZonedDateTime zdt3 = zdt1.withZoneSameInstant(london);
        System.out.println(zdt3);
        zdt3 = zdt1.withZoneSameInstant(tokyo);
        System.out.println(zdt3);
        zdt3 = zdt1.withZoneSameInstant(sydney);
        System.out.println(zdt3);

        //Exercise 2.7 on Leftovers
        zdt1 = ZonedDateTime.of(LocalDateTime.of(2026, 1, 1, 12, 0), la)
                .withZoneSameInstant(ZoneOffset.UTC);
        zdt2 = ZonedDateTime.of(LocalDateTime.of(2026, 7, 1, 12, 0), la)
                .withZoneSameInstant(ZoneOffset.UTC);
        System.out.println(zdt1 + " " + zdt2);
        zdt1 = ZonedDateTime.of(LocalDateTime.of(2026, 1, 1, 12, 0), ZoneId.of("-8"))
                .withZoneSameInstant(ZoneOffset.UTC);
        zdt2 = ZonedDateTime.of(LocalDateTime.of(2026, 7, 1, 12, 0), ZoneId.of("-8"))
                .withZoneSameInstant(ZoneOffset.UTC);
        System.out.println(zdt1 + " " + zdt2);

        //Exercise 2.9 on Leftovers
        DateTimeFormatter dParser = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.US);
        LocalDate date = LocalDate.parse("28 September 2026", dParser);
        DateTimeFormatter tParser = DateTimeFormatter.ofPattern("h:mm a", Locale.US);
        LocalTime time = LocalTime.parse("3:07 PM", tParser);
        DateTimeFormatter form = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String fDate = date.format(form);
        System.out.println(time + " " + fDate);

        //Exercise 2.10 on Leftovers
        LocalDate d = LocalDate.of(2000, 1, 1);
        d = d.plusDays(10);
        System.out.println(d);


    }
}
