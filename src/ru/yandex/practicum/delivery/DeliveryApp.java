package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {
    private static final int MAX_BOX_WEIGHT = 50;

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(MAX_BOX_WEIGHT);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(MAX_BOX_WEIGHT);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(MAX_BOX_WEIGHT);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportStatuses();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить местоположение отслеживаемых посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Скоропортящаяся");
        System.out.println("3 — Хрупкая");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки:");
        int weight = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (type) {
            case 1:
                StandardParcel standardParcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(standardParcel);
                standardBox.addParcel(standardParcel);
                break;
            case 2:
                System.out.println("Введите срок годности:");
                int timeToLive = scanner.nextInt();
                scanner.nextLine();
                PerishableParcel perishableParcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
                allParcels.add(perishableParcel);
                perishableBox.addParcel(perishableParcel);
                break;
            case 3:
                FragileParcel fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fragileParcel);
                trackableParcels.add(fragileParcel);
                fragileBox.addParcel(fragileParcel);
                break;
            default:
                System.out.println("Неверный тип посылки.");
                return;
        }
        System.out.println("Посылка успешно добавлена!");
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Список посылок пуст.");
            return;
        }
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки всех посылок: " + totalCost);
    }

    private static void reportStatuses() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Нет посылок, поддерживающих трекинг.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();

        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Выберите тип коробки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Скоропортящаяся");
        System.out.println("3 — Хрупкая");
        int boxType = scanner.nextInt();
        scanner.nextLine();

        List<? extends Parcel> parcelsInBox;

        switch (boxType) {
            case 1:
                parcelsInBox = standardBox.getAllParcels();
                break;
            case 2:
                parcelsInBox = perishableBox.getAllParcels();
                break;
            case 3:
                parcelsInBox = fragileBox.getAllParcels();
                break;
            default:
                System.out.println("Неверный тип коробки.");
                return;
        }

        if (parcelsInBox.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }

        System.out.println("Содержимое коробки:");
        for (Parcel parcel : parcelsInBox) {
            System.out.println("- " + parcel.getDescription());
        }
    }
}
