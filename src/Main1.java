public class Main1 {
    public static void main(String[] args) {
        // Объявляем переменную для стоимости билета
        int ticketPrice = 25676; // рублей

        // Объявляем переменную для количества рублей за одну милю
        int rublesPerMile = 20;

        // Рассчитываем количество бонусных миль
        int bonusMiles = ticketPrice / rublesPerMile;

        // Выводим результат на экран
        System.out.println("За билет стоимостью " + ticketPrice + " рублей");
        System.out.println("Начислено бонусных миль: " + bonusMiles);
    }
}
