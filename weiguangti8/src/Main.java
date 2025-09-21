import java.io.*;
public class Main {
    public static void main(String[] args) {
        try(BufferedReader information=new BufferedReader(new FileReader("data.txt"))){
            String line;
            int sum=0;
            int integer=0;
            boolean empty=true;
            while ((line=information.readLine())!=null){
                empty=false;
                try {
                    sum+=Integer.parseInt(line);
                    integer++;
                }catch (NumberFormatException e){
                    System.out.println("读取到的内容格式错误:"+line);
                }
            }
            if(empty){
                throw new EmptyFileException("文件为空");
            }
            double average=(double)sum/integer;
            System.out.println(average);
        }catch (java.io.FileNotFoundException e){
            System.out.println("文件未找到");
        }catch (EmptyFileException e){
            System.out.println(e.getMessage());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}