import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BonusServiceTest {

    @Test
    void shouldCalculateForRegisteredAndUnderLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1000;
        boolean registered = true;
        long expected = 30;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку:
        Assertions.assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateForRegisteredAndOverLimit() {
        BonusService service = new BonusService();

        // подготавливаем данные:
        long amount = 1_000_000;
        boolean registered = true;
        long expected = 500;

        // вызываем целевой метод:
        long actual = service.calculate(amount, registered);

        // производим проверку:
        Assertions.assertEquals(expected, actual);
    }

        // ДОПОЛНИТЕЛЬНЫЙ ТЕСТ №1
    @Test
    void shouldCalculateForUnregisteredAndUnderLimit() {
        BonusService service = new BonusService();

        long amount = 1000;
        boolean registered = false;
        long expected = 10; // 1% от 1000 = 10

        long actual = service.calculate(amount, registered);

        Assertions.assertEquals(expected, actual);
        }

        // ДОПОЛНИТЕЛЬНЫЙ ТЕСТ №2
    @Test
    void shouldCalculateForUnregisteredAndOverLimit() {
        BonusService service = new BonusService();

        long amount = 100_000; // 1% от 100_000 = 1000, что > 500
        boolean registered = false;
        long expected = 500; // лимит

        long actual = service.calculate(amount, registered);

            Assertions.assertEquals(expected, actual);
        }

        // ДОПОЛНИТЕЛЬНЫЙ ТЕСТ №3
    @Test
    void shouldApplyLimitWhenBonusExactly500() {
        BonusService service = new BonusService();

        long amount = 50_000; // 1% = 500, 3% от 16667 тоже = 500
        boolean registered = false;
        long expected = 500;

        long actual = service.calculate(amount, registered);

        Assertions.assertEquals(expected, actual);
        }
    }