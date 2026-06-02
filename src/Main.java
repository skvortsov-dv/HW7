import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Task 1
        System.out.println("Task 1");
        int firstFriday = 1;
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.printf("Сегодня пятница, %d-е число. Необходимо подготовить отчет%n", i);
            }
        }

        //Task 2
        System.out.println("Task 2");
        // Первая версия с использованием do-while
        int distanceCovered = 0; // Инициализация переменной с пройденной дистанцией
        int marathonDistance = 42195; // Дистанция марафона в метрах

        do {
            int remainingDistance = marathonDistance - distanceCovered;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");
            distanceCovered += 500; // Увеличение пройденной дистанции на 500 метров
        } while (distanceCovered <= marathonDistance);

        // Вторая версия с использованием for
        int allDistance = 42195; // Дистанция марафона в метрах

        for (int allCovered = 0; allCovered <= allDistance; allCovered += 500) {
            int remainingDistance = allDistance - allCovered;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");
        }

        //Task 3
        // while
        {
            System.out.println("Task 3");

            System.out.print("Введите сумму бюджета (в рублях): ");
            int budget = scanner.nextInt(); // Считываем бюджет
            int day = 1; // Инициализируем текущий день

            while (budget > 0) {
                if (day % 5 == 0) {
                    // Пропускаем пятый день, парковка бесплатная
                    System.out.println("День " + day + ": парковка бесплатная.");
                } else {
                    // Вычитаем 100 рублей из бюджета
                    budget -= 100;
                    System.out.println("День " + day + ": парковка оплачена, оставшийся бюджет: " + budget + " рублей.");
                }
                day++; // Переходим к следующему дню
            }

            System.out.println("Парковка завершена. Всего дней: " + (day - 1));
        }
        {
            // for
            System.out.print("Введите сумму бюджета (в рублях): ");
            int budget = scanner.nextInt(); // Считываем бюджет
            int day = 1;
            for (; budget > 0; day++) {
                if (day % 5 == 0) {
                    // Пропускаем пятый день, парковка бесплатная
                    System.out.println("День " + day + ": парковка бесплатная.");
                } else {
                    // Вычитаем 100 рублей из бюджета
                    budget -= 100;
                    System.out.println("День " + day + ": парковка оплачена, оставшийся бюджет: " + budget + " рублей.");
                }
            }

            System.out.println("Парковка завершена. Всего дней: " + (budget < 0 ? (day - 1) : day));
        }

        //Task 4
        System.out.println("Task 4");
        int month = 0; // Текущий номер месяца
        double total = 0; // Текущая сумма накоплений
        double monthlyContribution = 15000; // Ежемесячное пополнение
        double interestRate = 0.07; // Процентная ставка
        double targetAmount = 12000000; // Целевая сумма накоплений

        while (true) {
            month++; // Увеличиваем номер месяца
            total += monthlyContribution; // Добавляем ежемесячное пополнение

            // Проверяем, если текущий месяц кратен 6, начисляем проценты
            if (month % 6 == 0) {
                total += total * interestRate; // Начисляем 7% от накопленной суммы
            }

            // Выводим номер месяца и текущую сумму накоплений
            System.out.printf("Месяц %d: Текущая сумма накоплений: %.2f ₽\n", month, total);

            // Проверяем, достигли ли мы целевой суммы
            if (total >= targetAmount) {
                break; // Завершаем цикл, если сумма превышает 12 млн ₽
            }
        }

        System.out.println("Накопления достигли целевой суммы в " + targetAmount + " ₽ за " + month + " месяцев.");

        //Task 5
        System.out.println("Task 5");

        // Объявляем переменные
        int charge = 20; // Начальный уровень заряда
        int minute = 0; // Счетчик времени зарядки
        int overheats = 0; // Количество перегревов

        // Цикл, который выполняется, пока заряд меньше 100% и количество перегревов меньше или равно 3
        while (charge < 100 && overheats < 3) {
            minute++; // Увеличиваем счетчик времени зарядки

            // Проверяем, перегревается ли устройство каждые 10 минут
            if (minute % 10 == 0) {
                overheats++; // Увеличиваем количество перегревов
                System.out.println("Перегрев! Зарядка приостановлена на 2 минуты.");
                minute += 2; // Пропускаем зарядку на 2 минуты
                continue; // Переходим к следующей итерации цикла
            }

            // Если устройство не перегрелось, увеличиваем заряд на 2%
            charge += 2;

            // Проверяем, если количество перегревов превышает 3
            if (overheats > 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break; // Завершаем зарядку
            }
        }

        // Выводим итоговое сообщение о времени зарядки
        System.out.println("Время зарядки составило " + minute + " минут.");
    }
}





