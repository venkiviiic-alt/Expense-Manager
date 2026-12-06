import java.io .*;
public class FileHandler {
    String data;
    FileHandler(String data){
        this.data=data;
        try{
            String appData = System.getenv("APPDATA");
            File folder = new File(appData, "ExpenseManager");
            if (!folder.exists()) {
                folder.mkdirs();
            }
            File file = new File(folder, "Expense.txt");
            FileWriter fobj=new FileWriter(file);
            fobj.write(data);
            fobj.close();
        }
        catch(Exception E){System.out.println("Error Occured");}
    }
    FileHandler(){
        data="";
        try{
            String appData = System.getenv("APPDATA");
            File folder = new File(appData, "ExpenseManager");
            if (!folder.exists()) {
                folder.mkdirs();
            }
            File file = new File(folder, "Expense.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            FileReader fobj=new FileReader(file);
            BufferedReader br=new BufferedReader(fobj);
            
            String temp="";
            while((temp=br.readLine())!=null){
                data=data+temp+"\n";                                    
            }
            br.close();
            fobj.close();
        }
        catch(Exception E){E.printStackTrace();}
    }
    String getData(){return data;}
}
