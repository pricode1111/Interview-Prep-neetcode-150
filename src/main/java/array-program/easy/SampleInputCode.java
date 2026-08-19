import java.io.Console;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class SampleInputCode {
    public static void main(String[] args) throws IOException {
       Console con = System.console();
       System.out.println(null != con);

       BufferedReader br = new BufferedReader(new InputStreamReader(System.in, con.charset()));
    char c ;
       do {
       c = (char) br.read();
        System.out.println(c);
       } while(c!= 'q' || c!='Q');

    }
}
