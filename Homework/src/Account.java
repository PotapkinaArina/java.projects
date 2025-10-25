import java.util.Scanner;
import java.util.ArrayList;

public class Account {
    private static int count = 1;
    private int id;
    private String name;
    private double balance;
    private ArrayList<Transaction> transactions;
    private transient Scanner sc;
    
    public Account(String name, Scanner scanner) {
        this.name = name;
        this.balance = 0;
        this.transactions = new ArrayList<>();
        this.id = nextId();
        this.sc = scanner;
        System.out.println("Создание счёта завершено успешно");
    }

    private static int nextId() {
        return count++;
    } //присвоение уникального id 
    
    public double getBalance() {
        return balance;
    }
    public static int getCount() {
        return count;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public static void setCount(int count) {
        Account.count = count;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setTransactions(ArrayList<Transaction> transactions) {
        this.transactions = transactions;
    }

    //логика управления финансами

    public void refill() {
        while (true) {
            System.out.println("Введите денежную сумму");
            try {
                double sum = Double.parseDouble(sc.nextLine());;
                if(sum <= 0) {
                    System.out.println("Денежная сумма внесения должна быть положительной.");
                    continue;
                }  
                this.balance = this.balance + sum; 
                transactions.add(new Refill(sum));
                System.out.println("Пополнение прошло успешно. Текущий баланс: " + this.balance);
                break;
            
            } catch(NumberFormatException e) {
                System.out.println("Неверный формат суммы. Пожалуйста, введите число.");
            }
        }   
    }

    public void withdrawal() {
        while (true) {
            System.out.println("Введите денежную сумму");
            try {
                double sum = Double.parseDouble(sc.nextLine());
                if(sum <= 0) {
                    System.out.println("Денежная сумма снятия должна быть положительной.");
                    continue;
                }
                if(this.balance - sum < 0) {
                    System.out.println("Недостаточно средств на счёте.");
                    continue;
                }

                this.balance = this.balance - sum;
                transactions.add(new Withdrawal(sum));
                System.out.println("Снятие прошло успешно. Текущий баланс: " + this.balance);
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат суммы. Пожалуйста, введите число.");
            }    
        }
    }
    
    //логика поиска транзакций по атрибуту

    public void transactionSearchMenu() {
        while(true) {
            System.out.println("Выберите тип поиска транзакции по атрибутам:");
            System.out.println("Поиск транзакций: ");
            System.out.println("1. По дате");
            System.out.println("2. По типу");
            System.out.println("3. По сумме");
            System.out.println("0. Выход");
            String input = sc.nextLine();
            try {
                int number = Integer.parseInt(input);
                ArrayList<Transaction> res = new ArrayList<>();
                switch (number) {
                case 1:
                     res = searchByDate();
                     break;
                case 2:
                    res = searchByType();
                    break;
                case 3:
                    res = searchBySum();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Выберите корректное значение для поиска транзакции по атрибуту");
                    continue;
                }
                printRes(res);
            } catch(NumberFormatException e) {
                System.out.println("Выберите корректное значение для поиска транзакции по атрибуту");
            }
        }
    }

    public ArrayList<Transaction> searchByDate() {
        System.out.println("Начинаем поиск транзакции");
        System.out.print("Введите дату транзакции ");
        ArrayList<Transaction> result = new ArrayList<>();
        String dateStr = sc.nextLine();
        try {
            java.time.LocalDate date = java.time.LocalDate.parse(dateStr);
            for(Transaction x: this.transactions) {
                if(x.getTransactionTime().toLocalDate().equals(date)) {
                    result.add(x);
                }
            }

        } catch (Exception e) {
            System.out.println("Введите корректную дату транзакции в формате гггг-мм-дд");
        }
        return result;
    }
    
    public ArrayList<Transaction> searchByType() {
        System.out.println("Начинаем поиск транзакции");
        System.out.print("Введите тип транзакции: Пополнение средств - 1 / Снятие средств - 2 ");
        ArrayList<Transaction> result = new ArrayList<>();
        String input = sc.nextLine();
        try {
        int type = Integer.parseInt(input);
        String name;
        if(type == 1) {
            name = "Пополнение средств";
        }
        else if(type == 2) {
            name = "Снятие средств";
        }
        else {
             System.out.println("Введите корректное значение 1 или 2");
             return searchByType();
        }
        for(Transaction x : this.transactions) {
            if(x.getName().equalsIgnoreCase(name)) {
                result.add(x);
            }
        }

        if (result.isEmpty()) {
            System.out.println("Транзакции с типом '" + type + "' не найдены.");
        }
    } catch (NumberFormatException e) {
             System.out.println("Введите корректное значение 1 или 2");
    }
        return result;
    }
    
    public ArrayList<Transaction> searchBySum() {
        System.out.println("Начинаем поиск транзакции");
        System.out.print("Введите сумму транзакции: ");
        ArrayList<Transaction> result = new ArrayList<>();
        String input = sc.nextLine();
        try {
            Double sum =  Double.parseDouble(input);
            if(sum > 0) {
            for(Transaction x: this.transactions) {
                if(Math.abs(x.getSum() - sum) < 1e-9) {
                    result.add(x);
                }
            }
            if (result.isEmpty()) {
            System.out.println("Транзакции с суммой " + sum + " не найдены.");
            }
            } else {
                System.out.println("Введите корректный тип транзакции");
                searchBySum();
            }
        } catch(NumberFormatException e) {
             System.out.println("Введите корректный тип транзакции");
        }
        return result;  
    }
   
    public void printRes(ArrayList<Transaction> res) {
        if (res.isEmpty()) {
            System.out.println("Транзакции не найдены.");
        } else {
            System.out.println("Найдено транзакций : " + res.size());
            int transactionNumber = 1;
            for (Transaction transaction : res) {
                System.out.println("Данные транзакции номер: " + transactionNumber++);
                System.out.println("Тип транзакции : " + transaction.getName() + "\nДата транзакции : " + transaction.getFormattedTransactionTime() +
                "\nСумма транзакции : " + transaction.getSum());
            }
        }
    }

    public void accountInfo() {
        System.out.println("Основные данные счёта : " + "\nИмя владельца счёта : " + name + "\nНомер счёта : " + id 
        + "\nБаланс : " + balance);
    }

    public void menu() {
        while (true) {
        System.out.println("\nВыберите тип операции для выполнения :");
        System.out.println("1. Пополнение средств");
        System.out.println("2. Снятие средств");
        System.out.println("3. Данные счёта");
        System.out.println("4. Поиск транзакций по атрибуту");
        System.out.println("5. Удаление счёта");

        String input = sc.nextLine();
        try {
           int number = Integer.parseInt(input);     
           switch (number) {
            case 1:
                refill();
                break;
            case 2:
                withdrawal();
                break;
            case 3:
                accountInfo();
                break;
            case 4: 
                transactionSearchMenu();
                break;
            case 5:
                System.out.println("Удаление прошло успешно");
                return;
            default:
                System.out.println("Выберите корректное значение операции");
                break;
           }
       } catch(NumberFormatException e) {
           System.out.println("Выберите корректное значение операции");
           menu();
         }
       }
   }
    
}