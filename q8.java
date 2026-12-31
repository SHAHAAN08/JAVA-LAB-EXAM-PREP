// FILE IO
import java.io.BufferedWriter;
import java.io.FileWriter;

public class q8 {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("shahaan.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Dragon ball");
            bw.newLine();
            bw.write("Dragon ball Z");
            bw.newLine();
            bw.write("Dragon ball GT");
            bw.newLine();
            bw.write("Dragon ball Z KAI");
            bw.newLine();
            bw.write("Dragon ball Z SUPER");
            bw.newLine();
            bw.write("Dragon ball DAIMA");
            bw.newLine();
            bw.write("Dragon ball SUPER BEERUS");
            bw.newLine();

            bw.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
