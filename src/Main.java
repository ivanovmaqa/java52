package lesson19;


import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        try {
            FileReader fileReader = new FileReader("test.txt");
            BufferedReader br = new BufferedReader(fileReader);
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e){
            e.printStackTrace();
        }

//        try {
//            FileInputStream fis = new FileInputStream("test.txt");
//            BufferedInputStream bis = new BufferedInputStream(fis);
//            System.out.println(Arrays.toString(bis.readAllBytes()));
////            int i;
////            while ((i = fis.read())!=-1)
////                System.out.println((char)i);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }


//        try {
//            FileWriter fw = new FileWriter("test.txt");
//            fw.append("Hello world!");
//            fw.append("hhh");
//            fw.flush();
//            fw.append("qqq");
//            fw.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }


//        try {
//            String str = "Hello world!";
//            FileOutputStream out = new FileOutputStream("test.txt");
//            byte[] buff = str.getBytes();
//            System.out.println(Arrays.toString(buff));
////            System.out.println((char)108);
////            out.write(88);
////            out.close();
//        } catch (FileNotFoundException e) {
//            System.out.println("Файл не найден");
//        } catch (IOException e) {
//            System.out.println("Файл не доступен");
//        }
    }
}
