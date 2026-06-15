public class Main {
    public static void main(String[] args) {
        BonusService service = new BonusService();

        // Проверяем разные сценарии
        long result1 = service.calculate(1000, true);
        System.out.println("Зарегистрированный, сумма 1000: " + result1); // Ожидаем: 30

        long result2 = service.calculate(1_000_000, true);
        System.out.println("Зарегистрированный, сумма 1_000_000: " + result2); // Ожидаем: 500

        long result3 = service.calculate(1000, false);
        System.out.println("Незарегистрированный, сумма 1000: " + result3); // Ожидаем: 10

        long result4 = service.calculate(100_000, false);
        System.out.println("Незарегистрированный, сумма 100_000: " + result4); // Ожидаем: 500
    }
}
