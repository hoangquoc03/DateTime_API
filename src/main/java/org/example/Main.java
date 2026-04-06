package org.example;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Event;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static List<Event> events = new ArrayList<>();
    private  static Scanner scanner  = new Scanner(System.in);
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Kiểm tra trạng thái sự kiện");
            System.out.println("3. In danh sách sự kiện");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addEvent();
                case 2 -> checkEventStatus();
                case 3 -> showEvents();
                case 0 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addEvent() {
        try {
            System.out.print("Nhập tên sự kiện: ");
            String name = scanner.nextLine();

            System.out.print("Nhập thời gian bắt đầu (dd/MM/yyyy HH:mm): ");
            String startStr = scanner.nextLine();
            LocalDateTime start = LocalDateTime.parse(startStr, formatter);

            System.out.print("Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
            String endStr = scanner.nextLine();
            LocalDateTime end = LocalDateTime.parse(endStr, formatter);

            if (end.isBefore(start)) {
                System.out.println("Thời gian kết thúc phải sau thời gian bắt đầu!");
                return;
            }

            events.add(new Event(name, start, end));
            System.out.println("Đã thêm sự kiện!");
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày giờ! Vui lòng nhập lại theo dd/MM/yyyy HH:mm.");
        }
    }

    private static void checkEventStatus() {
        if (events.isEmpty()) {
            System.out.println("Danh sách sự kiện trống.");
            return;
        }

        System.out.print("Nhập tên sự kiện cần kiểm tra: ");
        String name = scanner.nextLine();

        Event found = events.stream()
                .filter(e -> e.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);

        if (found == null) {
            System.out.println("Không tìm thấy sự kiện.");
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(found.getStartDate())) {
            System.out.println("Sự kiện '" + found.getName() + "' sắp diễn ra.");
        } else if (now.isAfter(found.getEndDate())) {
            System.out.println("Sự kiện '" + found.getName() + "' đã kết thúc.");
        } else {
            System.out.println("Sự kiện '" + found.getName() + "' đang diễn ra.");
        }
    }

    private static void showEvents() {
        if (events.isEmpty()) {
            System.out.println("Danh sách sự kiện trống.");
        } else {
            events.forEach(System.out::println);
        }
    }

}