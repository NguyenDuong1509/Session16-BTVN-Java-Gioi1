package Ss16Rikke.Gioi1.presentation;

import Ss16Rikke.Gioi1.model.Message;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatApp {
    private static final DateTimeFormatter DATE_INPUT_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final List<Message> messages = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new ChatApp().run();
    }

    private void run() {
        while (true) {
            System.out.print("Nhap ten nguoi gui (hoac 'exit' de thoat): ");
            String sender = scanner.nextLine().trim();
            if ("exit".equalsIgnoreCase(sender)) {
                System.out.println("Tam biet!");
                break;
            }
            if (sender.isEmpty()) {
                System.out.println("Ten nguoi gui khong duoc de trong.");
                System.out.println();
                continue;
            }

            System.out.print("Nhap noi dung tin nhan: ");
            String content = scanner.nextLine().trim();
            if (content.isEmpty()) {
                System.out.println("Noi dung tin nhan khong duoc de trong.");
                System.out.println();
                continue;
            }

            messages.add(new Message(sender, content, LocalDateTime.now()));
            handleAction();
            System.out.println();
        }
        scanner.close();
    }

    private void handleAction() {
        System.out.print("Nhap 'history' de xem lich su, hoac 'filter' de loc tin nhan theo nguoi gui, "
                + "hoac 'date' de loc theo ngay: ");
        String action = scanner.nextLine().trim().toLowerCase();

        switch (action) {
            case "history":
                showHistory();
                break;
            case "filter":
                filterBySender();
                break;
            case "date":
                filterByDate();
                break;
            default:
                System.out.println("Bo qua chuc nang loc.");
        }
    }

    private void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chua co tin nhan nao.");
            return;
        }
        System.out.println("Lich su chat:");
        messages.forEach(System.out::println);
    }

    private void filterBySender() {
        if (messages.isEmpty()) {
            System.out.println("Chua co tin nhan nao.");
            return;
        }
        System.out.print("Nhap ten nguoi gui de loc: ");
        String sender = scanner.nextLine().trim();
        System.out.println("Tin nhan tu " + sender + ":");
        messages.stream()
                .filter(message -> message.getSender().equalsIgnoreCase(sender))
                .forEach(System.out::println);
    }

    private void filterByDate() {
        if (messages.isEmpty()) {
            System.out.println("Chua co tin nhan nao.");
            return;
        }
        System.out.print("Nhap ngay (dd-MM-yyyy): ");
        String dateInput = scanner.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(dateInput, DATE_INPUT_FORMAT);
            System.out.println("Tin nhan trong ngay " + date + ":");
            messages.stream()
                    .filter(message -> message.getTimestamp().toLocalDate().equals(date))
                    .forEach(System.out::println);
        } catch (DateTimeParseException ex) {
            System.out.println("Dinh dang ngay khong hop le. Vui long nhap theo dd-MM-yyyy.");
        }
    }
}

