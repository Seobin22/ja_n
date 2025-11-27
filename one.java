import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class one {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try (FileWriter fw = new FileWriter("data.txt", true)) {
            fw.write("\n");
            System.out.print("계좌번호 : ");
            String code = scan.next();

            System.out.print("이름 : ");
            String own = scan.next();

            System.out.print("초기잔액 : ");
            int bal = scan.nextInt();

            System.out.print("비밀번호 : ");
            String pw = scan.next();

            fw.write(code + " " + own + " " + bal + " " + pw + "\n");

            System.out.println("계좌 등록 완료!");
        }
        catch (IOException e) {
            System.out.println("파일 저장 실패!");
        }
    }
}
