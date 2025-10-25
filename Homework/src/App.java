import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    private static Account user = null;
    public static void main(String[] args) throws Exception {
        while (true) {
            if(user == null) {
            System.out.println("Чтобы воспользоваться приложением, создайте банковский счёт");
            System.out.println("Создать банковский счёт? Введите 1, если вы хотите продолжить / 2, если вы хотите закрыть приложение");
            String answer = scanner.nextLine().trim();
            try {
                int pars = Integer.parseInt(answer);
                switch (pars) {
                    case 1:
                        System.out.println("Введите имя пользователя :");
                        String name = scanner.nextLine();
                        user = new Account(name, scanner);
                        break;                    
                    case 2:
                        scanner.close();
                        return;
                    default:
                        System.out.println("Неверный ввод");
                        break;
                }
            } catch(NumberFormatException e) {
                 System.out.println("Неверный ввод. Введите число 1 или 2.");
                }
            }
            else {
                user.menu();
                user = null;
            }
        }
    };
}
