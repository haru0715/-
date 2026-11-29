
import java.io.*;
import java.util.*;

class Homework9 {
    public static void main(String[] args) throws IOException {
        HashMap<String, String> map = new HashMap<String, String>();

        BufferedReader f = new BufferedReader(new FileReader("db.txt"));
        String line;

        while ((line = f.readLine()) != null) {
            line = line.trim();
            String[] data = line.split("\\s+");
            map.put(data[0], data[1]);
        }

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id : ");
            String id = sc.nextLine().trim();

            if (!map.containsKey(id)) {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                continue;
            }

            System.out.print("password : ");
            String password = sc.nextLine().trim();

            if (map.get(id).equals(password)) {
                System.out.println("id와 비밀번호가 일치합니다.");
                break;
            }
            else {
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
            }
        }
    }
}
