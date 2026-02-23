
//Задача – создать программу об учете сотрудников компании
//Необходимо вывести список сотрудников, дать возможность выбрать конкретного сотрудника и отобразить все его действия в течении дня

import java.util.Scanner;

class Employee {
    String firstName;
    String lastName;
    int age;
    String position;
    String specialSkills;

    public Employee(String fName, String lName, int age, String pos, String skills) {
        this.firstName = fName;
        this.lastName = lName;
        this.age = age;
        this.position = pos;
        this.specialSkills = skills;
    }

    public void showDayInfo() {
        System.out.println(position + " " + firstName + " " + lastName + " пришел на работу.");

        if (position.equals("Уборщик")) {
            System.out.println("Обязанности: уборка помещений.");
            System.out.println("Обедает: 30 минут.");
        } else if (position.equals("Водитель")) {
            System.out.println("Обязанности: перевозка грузов.");
            System.out.println("Обедает: 40 минут.");
        } else if (position.equals("Менеджер")) {
            System.out.println("Обязанности: работа с клиентами.");
            System.out.println("Обедает: 60 минут.");
        } else if (position.equals("Охранник")) {
            System.out.println("Обязанности: охрана объекта.");
            System.out.println("Обедает: 20 минут.");
        }

        System.out.println(position + " " + firstName + " " + lastName + " ушел домой.");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Иван", "Петров", 45, "Уборщик", "Химчистка");
        staff[1] = new Employee("Сергей", "Волков", 34, "Водитель", "Категория С");
        staff[2] = new Employee("Илья", "Кузьмин", 25, "Менеджер", "Переговоры");
        staff[3] = new Employee("Олег", "Громов", 50, "Охранник", "Лицензия");

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < staff.length; i++) {
            System.out.println(i + ". " + staff[i].position + " " + staff[i].firstName + " " + staff[i].lastName);
        }

        System.out.print("\nВведите номер сотрудника (0-3): ");
        if (sc.hasNextInt()) {
            int index = sc.nextInt();
            if (index >= 0 && index < staff.length) {
                System.out.println("\n--- Действия в течении дня ---");
                staff[index].showDayInfo();
            }
        }

        sc.close();
    }
}