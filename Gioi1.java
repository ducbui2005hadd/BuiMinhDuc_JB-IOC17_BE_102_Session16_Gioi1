import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Gioi1 {
    static class Message {
        private String sender;
        private String content;
        private LocalDateTime timestamp;

        public Message(String sender, String content) {
            this.sender = sender;
            this.content = content;
            this.timestamp = LocalDateTime.now();
        }

        public String getSender() {
            return sender;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            return "[" + timestamp.format(formatter) + "] " + sender + ": " + content;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Message> messages = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine();

            Message newMessage = new Message(sender, content);
            messages.add(newMessage);

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("history")) {
                System.out.println("Lịch sử chat:");
                for (Message msg : messages) {
                    System.out.println(msg);
                }
            } else if (choice.equalsIgnoreCase("filter")) {
                System.out.println("Nhập tên người gửi để lọc:");
                String filterSender = scanner.nextLine();
                System.out.println("Tin nhắn từ " + filterSender + ":");
                messages.stream()
                        .filter(msg -> msg.getSender().equalsIgnoreCase(filterSender))
                        .forEach(System.out::println);
            } else if (choice.equalsIgnoreCase("date")) {
                System.out.println("Nhập ngày (dd-MM-yyyy):");
                String dateStr = scanner.nextLine();
                try {
                    LocalDate date = LocalDate.parse(dateStr, dateFormatter);
                    System.out.println("Tin nhắn trong ngày " + date);
                    messages.stream()
                            .filter(msg -> msg.getTimestamp().toLocalDate().equals(date))
                            .forEach(System.out::println);
                } catch (DateTimeParseException e) {
                    System.out.println("Định dạng ngày không hợp lệ.");
                }
            }
        }
    }
}