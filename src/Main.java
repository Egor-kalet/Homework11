import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        /// Задача 1
        System.out.println("Задача 1");
        leapYear(2000);

        /// Задача 2
        System.out.println("Задача 2");
        recUpdate(1, 2020);

        /// Задача 3
        System.out.println("Задача 3");
        deliveryDistance(50);



    }


    public static void leapYear(int year) {
        if (year >= 1584) {
            if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
                System.out.println(year + " год является високосным");
            } else {
                System.out.println(year + " год не является високосным");
            }
        }
    }

    public static void recUpdate(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        switch (clientOS) {
            case 0:
                if (clientDeviceYear < currentYear) {
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                } else {
                    System.out.println("Установите версию приложения для iOS по ссылке");
                }
                break;
            case 1:
                if (clientDeviceYear < currentYear) {
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
                } else {
                    System.out.println("Установите версию приложения для Android по ссылке");
                }
                break;
            default:
                System.out.println("Неизвестная операционная система. Проверьте ввод");
        }
    }

    public static void deliveryDistance(int deliveryDist) {


        int i = 0;
        if (deliveryDist <= 20) {
            i = i + 1;
            System.out.println("Потребуется дней: " + i);
        } else if (deliveryDist > 20 && deliveryDist <= 60) {
            i = i + 2;
            System.out.println("Потребуется дней: " + i);
        } else if (deliveryDist > 60 && deliveryDist <= 100) {
            i = i + 3;
            System.out.println("Потребуется дней: " + i);
        } else {
            System.out.println("Свыше 100 км доставки нет");
        }


    }

}
