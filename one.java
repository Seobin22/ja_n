import java.io.*;

import java.util.Scanner;

class GoodsInfo
{
	String code, own,pw;
    int bal;
	static int gcnt = 0; //생성된 객체의 수를 관리.(제품 종류의 수)
	GoodsInfo(String code, String own, int bal, String pw)
	{
        this.code = code;
        this.bal = bal;
        this.own = own;
        this.pw = pw;
	}
	void show() { System.out.println(code+":"+own+":"+bal+":"+pw);	}
	
    void plus()
    {
    
        System.out.println("새로운 계좌를 추가합니다.");
              Scanner s1 = new Scanner(System.in);
              Scanner s2 = new Scanner(System.in);
              Scanner s3 = new Scanner(System.in);
              Scanner s4 = new Scanner(System.in);
              String c1=sc.nextLine();

                String c2=sc.nextLine();
                int c3=sc.nextInt();
                String c4=sc.nextLine();
        
    }



	static GoodsInfo[] fileread(String path)
	{
		GoodsInfo[] g = new GoodsInfo[100];
		
        LineNumberReader reader = null;
        try {
          // 파일을 "UTF-8" 방식으로 읽으라고 강제로 지정합니다.
reader = new LineNumberReader(new InputStreamReader(new FileInputStream(path), "UTF-8"));
            while (true) {
                String str = reader.readLine(); // 파일에서 한줄 읽어오기
                if (str == null) // 읽을 내용이 없다 
                    break;
                   
                String[] s = str.split(" "); // str = "사이다 1000"
                                             // s[0] = "사이다"
                                        // s[1] = "1000"
                g[gcnt++] = new GoodsInfo(s[0],s[1],Integer.parseInt(s[2]),s[3]); 
            }
        }
        catch (FileNotFoundException fnfe) {
            System.out.println("파일이 존재하지 않습니다.");
        }
        catch (IOException ioe) {
            System.out.println("파일을 읽을 수 없습니다.");
        }
        finally {
            try {
                reader.close();
            }          
            catch (Exception e) {
            }
            
        }
        return g;
	}
	
}

class one {
    public static void main(String args[]) {
    	GoodsInfo[] g = GoodsInfo.fileread("data.txt");
    	for(int i=0; i < GoodsInfo.gcnt; i++)
    	{
    		g[i].show();
    	}
    	
    	
    }
}
