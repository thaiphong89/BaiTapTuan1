import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> listBook = new ArrayList<>();
        
        // Dữ liệu mẫu
        listBook.add(new Book(1, "Lập trình Java Core", "Nam", 100000));
        listBook.add(new Book(2, "Lập trình Web", "Lan", 200000));
        listBook.add(new Book(3, "Cấu trúc dữ liệu", "Nam", 150000));
        listBook.add(new Book(4, "Python cơ bản", "Huy", 50000));

        int chon = 0;
        do {
            String menu = """
                    \n--- CHUONG TRINH QUAN LY SACH ---
                    1. Them 1 cuon sach
                    2. Xoa 1 cuon sach
                    3. Thay doi cuon sach
                    4. Xuat thong tin tat ca cac cuon sach
                    5. Tim cuon sach co tua de chua chu "Lap trinh"
                    6. Lay toi da K cuon sach co gia <= P
                    7. Tim sach theo danh sach tac gia
                    0. Thoat
                    Chon chuc nang: """;
    
            System.out.print(menu);
            
            try {
                String input = sc.nextLine();
                if (input.isEmpty()) continue;
                chon = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                continue;
            }

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input(sc);
                    listBook.add(newBook);
                    System.out.println("Da them sach thanh cong!");
                }
                case 2 -> {
                    System.out.print("Nhap ID sach can xoa: ");
                    int bookId = Integer.parseInt(sc.nextLine());
                    Optional<Book> bookToDelete = listBook.stream().filter(p -> p.getId() == bookId).findFirst();
                    if (bookToDelete.isPresent()) {
                        listBook.remove(bookToDelete.get());
                        System.out.println("Da xoa sach.");
                    } else {
                        System.out.println("Khong tim thay ID.");
                    }
                }
                case 3 -> {
                    System.out.print("Nhap ID sach can sua: ");
                    int bookId = Integer.parseInt(sc.nextLine());
                    Optional<Book> bookToEdit = listBook.stream().filter(p -> p.getId() == bookId).findFirst();
                    if (bookToEdit.isPresent()) {
                        System.out.print("Nhap gia moi: ");
                        long newPrice = sc.nextLong();
                        sc.nextLine();
                        bookToEdit.get().setPrice(newPrice);
                        System.out.println("Da cap nhat.");
                    } else {
                        System.out.println("Khong tim thay.");
                    }
                }
                case 4 -> {
                    System.out.println("\n--- DANH SACH SACH ---");
                    listBook.forEach(Book::output);
                }
                case 5 -> {
                    System.out.println("\n--- KET QUA TIM KIEM ---");
                
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lập trình"))
                            .toList();
                    list5.forEach(Book::output);
                }
                case 6 -> {
                    System.out.print("Nhap K: ");
                    int k = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap gia P: ");
                    long p = sc.nextLong();
                    sc.nextLine();
                    listBook.stream().filter(b -> b.getPrice() <= p).limit(k).forEach(Book::output);
                }
                case 7 -> {
                    System.out.print("Nhap tac gia (cach nhau boi dau phay): ");
                    String inputAuthors = sc.nextLine();
                    Set<String> authorSet = Arrays.stream(inputAuthors.split(","))
                            .map(String::trim).collect(Collectors.toSet());
                    listBook.stream().filter(b -> authorSet.contains(b.getAuthor())).forEach(Book::output);
                }
                case 0 -> System.out.println("Bye bye!");
            }
        } while (chon != 0);
    }
}