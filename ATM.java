import java.io.*;
import java.util.Scanner;

// ============== Account 클래스 ==============
class Account {
    private String code, own, pw;
    private int bal;

    Account(String code, String own, int bal, String pw) {
        this.code = code;
        this.own = own;
        this.bal = bal;
        this.pw = pw;
    }

    boolean deposit(int amnt) {
        if(amnt < 0) return false;
        bal += amnt;
        return true;
    }

    boolean withdraw(int amnt, String pw) {
        if(!this.pw.equals(pw)) return false;
        if(bal < amnt) return false;
        bal -= amnt;
        return true;
    }

    boolean transfer(Account acc, int amnt, String pw) {
        if(!withdraw(amnt, pw)) return false;
        return acc.deposit(amnt);
    }

    boolean show(String pw) {
        if(!this.pw.equals(pw)) return false;
        System.out.println(own + "님의 잔액 : " + bal);
        return true;
    }

    String getCode(){ return code; }
    String getOwner(){ return own; }
    int getBal(){ return bal; }

    // 저장용 문자열
    public String toString() {
        return code + " " + own + " " + bal + " " + pw;
    }

    static int find(Account acc[], int cnt, String code) {
        for(int i=0;i<cnt;i++) {
            if(acc[i].code.equals(code)) return i;
        }
        return -1;
    }
}

// ============== ATM MAIN ==============
public class ATM {
    static int accCnt = 0;

    // ----- 파일 읽기 -----
    public static Account[] loadFile(String path) {
        Account[] acc = new Account[100];
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while((line = br.readLine()) != null) {
                String[] s = line.split(" ");
                acc[accCnt++] = new Account(s[0], s[1], Integer.parseInt(s[2]), s[3]);
            }
            br.close();
        } catch(Exception e){
            System.out.println("data.txt 읽기 실패");
        }
        return acc;
    }

    // ----- 파일 저장 -----
    public static void saveFile(String path, Account acc[]) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));
            for(int i=0;i<accCnt;i++) {
                bw.write(acc[i].toString());
                bw.newLine();
            }
            bw.close();
        } catch(Exception e){
            System.out.println("저장 실패");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // 계좌 정보 읽기
        Account acc[] = loadFile("data.txt");

        while(true) {
            System.out.print("계좌번호 : ");
            String usercode = scan.next();

            if(usercode.equals("bye")) break;

            int idx = Account.find(acc, accCnt, usercode);

            if(idx < 0) {
                System.out.println("등록된 계좌가 아닙니다");
                continue;
            }

            System.out.println(acc[idx].getOwner() + "님 환영합니다.");

            int sel = 0;
            while(sel != 5) {
                System.out.print("1.입금 2.출금 3.송금 4.조회 5.종료 : ");
                sel = scan.nextInt();

                int amnt;
                String pw, code;

                switch(sel) {
                    case 1:
                        System.out.print("입금액 : ");
                        amnt = scan.nextInt();
                        if(acc[idx].deposit(amnt))
                            System.out.println("입금완료 (" + acc[idx].getBal() + ")");
                        else
                            System.out.println("입금실패");
                        break;

                    case 2:
                        System.out.print("출금액 : ");
                        amnt = scan.nextInt();
                        System.out.print("비밀번호 : ");
                        pw = scan.next();
                        if(acc[idx].withdraw(amnt, pw))
                            System.out.println("출금완료 (" + acc[idx].getBal() + ")");
                        else
                            System.out.println("출금실패");
                        break;

                    case 3:
                        System.out.print("송금계좌 : ");
                        code = scan.next();
                        int tidx = Account.find(acc, accCnt, code);

                        System.out.print("송금액 : ");
                        amnt = scan.nextInt();
                        System.out.print("비밀번호 : ");
                        pw = scan.next();

                        if(tidx < 0)
                            System.out.println("등록된계좌가 아닙니다");
                        else {
                            if(acc[idx].transfer(acc[tidx], amnt, pw))
                                System.out.println("송금완료 (" + acc[idx].getBal() + ")");
                            else
                                System.out.println("송금실패");
                        }
                        break;

                    case 4:
                        System.out.print("비밀번호 : ");
                        pw = scan.next();
                        acc[idx].show(pw);
                        break;
                }
            }

            // 거래 후 전체 저장
            saveFile("data.txt", acc);
        }
        System.out.println("프로그램 종료");
    }
}
