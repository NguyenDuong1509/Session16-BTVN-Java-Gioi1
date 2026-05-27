package Ss16Rikke.Kha2.presentation;

import Ss16Rikke.Kha2.model.Event;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Event> eventList = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        while (true) {
            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát):");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            LocalDateTime startDate = null;
            while (startDate == null) {
                System.out.println("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):");
                String startInput = scanner.nextLine();
                try {
                    startDate = LocalDateTime.parse(startInput, formatter);
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            LocalDateTime endDate = null;
            while (endDate == null) {
                System.out.println("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):");
                String endInput = scanner.nextLine();
                try {
                    endDate = LocalDateTime.parse(endInput, formatter);
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            Event event = new Event(name, startDate, endDate);
            eventList.add(event);
        }

        System.out.println("Danh sách sự kiện:");
        for (Event event : eventList) {
            System.out.println(event.toString());
        }
    }
}
