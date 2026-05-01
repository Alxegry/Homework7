public class Main {
    public static void main(String[] args) {

//        Задача 1
        int firstFriday = 1;
        for (int i = 0; i <= 31; i += 7) {
            int today = firstFriday + i;
            if (i % 7 == 0 && today <= 31) {
                System.out.println("Сегодня пятница, " + today + "-е число. Необходимо подготовить отчет");
            }
        }

//        Задача 2
//        Вариант 1
        int distance = 0;
        int metersLeft1;
        do {
            metersLeft1 = 42_195 - distance;
            System.out.println("Держитесь! Осталось " + metersLeft1 + " метров");
            distance += 500;
        } while (distance <= 42_195);
//        Вариант 2
        int metersLeft2;
        for (int i = 0; i <= 42_195; i += 500) {
            metersLeft2 = 42_195 - i;
            System.out.println("Держитесь! Осталось " + metersLeft2 + " метров");

        }

//        Задача 3
//        Вариант 1
        int sum1 = 1000;
        int day1 = 0;
        while (sum1 >= 100) {
            day1++;
            if (day1 % 5 == 0) {
                continue;
            }
            sum1 -= 100;
        }
        System.out.println(day1);
//        Вариант 2
        int sum2 = 1000;
        int day2 = 0;
        for (; ;) {
            if (sum2 < 100) {
                break;
            }
            day2++;
            if (day2 % 5 == 0) {
                continue;
            }
            sum2 -= 100;
        }
        System.out.println(day2);

//        Задача 4
        int month = 0;
        float total = 0f;
        do {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total += (total * 0.07f);
            }
            System.out.println(month + " - " + total);
            if (total >= 12_000_000) {
                break;
            }
        }
        while(true);

//        Задача 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев");
                if (overheats == 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + " %");
                    break;
                }
                minute += 2;
                continue;
            }
            charge += 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}