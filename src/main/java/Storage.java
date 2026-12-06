import java.util.Date;
import java.text.SimpleDateFormat;   // convert string to date and vice verca
import java.util.*;
public class Storage {
    ArrayList<Transaction> data=new ArrayList<>();
    ArrayList<Transaction>deldata=new ArrayList<>();
    Storage(){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        FileHandler obj=new FileHandler();
        String temp=obj.getData();
        if(temp.isEmpty()){return;}
        String list[]=temp.split("\n");
        for(String i:list){
            String t[]=i.split("\\|");
            String type=t[0];
            String category=t[1];
            double amount=Double.parseDouble(t[2]);
            try{
                Date date=formatter.parse(t[3]);
                String description=t[4];
                Transaction tobj=new Transaction(amount,date,description,category,type);
                data.add(tobj);
            }
            catch(Exception E){}
        }
    }
    ArrayList<Transaction> getData(){
        return data;
    }
    void save(){
        String savingData="";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        if(data==null){return;}
        for(Transaction i:data){
            savingData=savingData+i.type+"|";
            savingData=savingData+i.category+"|";
            savingData=savingData+i.amount+"|";
            savingData = savingData + formatter.format(i.date) + "|";
            savingData=savingData+i.description+"\n";
        }
        FileHandler obj=new FileHandler(savingData);
    }
    void add(Transaction obj){
        data.add(obj);
        save();
    }
    int deleteData(double amount,Date date,String type,String category){
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String tempd=formatter.format(date);
        try{
            if(!deldata.isEmpty()){deldata.clear();}
            for(Transaction i:data){
                if(i.amount==amount&&formatter.format(i.date).equals(tempd)&&i.type.equals(type)&&i.category.equals(category)){
                    deldata.add(i);
                }
            }
            if(deldata.size()==1){
                data.remove(deldata.get(0));
                return 1;
            }
            else if(deldata.isEmpty()){
                return 2;
            }
            else if(deldata.size()>1){
                return 3;
            }
            else{
                return 0;
            } 
        }
        catch(Exception E){return 0;}
    }
    ArrayList<Transaction> getDelData(){
        return deldata;
    }
    void deleteMultiple(ArrayList<Transaction> temp){
        
        for(Transaction obj:temp){
            Iterator<Transaction>ite=data.iterator();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            while(ite.hasNext()){
                Transaction t=ite.next();
                if((t.amount==obj.amount)&&(formatter.format(obj.date).equals(formatter.format(t.date)))&&(t.description.equals(obj.description))&&(t.category.equals(obj.category))&&(t.type.equals(obj.type))){
                    ite.remove();
                }
            }
        }
    }
    ArrayList<Transaction> getMonthly(String m,String y){
        ArrayList<Transaction>month=new ArrayList<>();
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        for(Transaction i:data){
            String d=formatter.format(i.date);
            String str[]=d.split("-");
            if(str[1].equals(m)&&str[0].equals(y)){
                month.add(i);
            }
        }
        return month;
    }
    ArrayList<Double> getIncomeExpense(String m,String y){
        ArrayList<Double>inc_exp=new ArrayList<>();
        double exp=0.0;
        double inc=0.0;
        double avgdaily;
        double noTransac=0;
        double hsp=0.0;
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        for(Transaction i:data){
            String d=formatter.format(i.date);
            noTransac++;
            String str[]=d.split("-");
            if(str[1].equals(m)&&str[0].equals(y)){
                if(i.type.equals("INCOME")){
                    inc=inc+i.amount;
                }
                else{
                    exp=exp+i.amount;
                    if(i.amount>hsp){
                        hsp=i.amount;
                    }
                }
            }
        }
        int noOfDays;
        switch(Integer.parseInt(m)){
            case 1:
                noOfDays=31;
                break;
            case 2:
                noOfDays=28;
                break;
            case 3:
                noOfDays=31;
                break;
            case 4:
                noOfDays=30;
                break;
            case 5:
                noOfDays=31;
                break;
            case 6:
                noOfDays=30;
                break;
            case 7:
                noOfDays=31;
                break;
            case 8:
                noOfDays=31;
                break;
            case 9:
                noOfDays=30;
                break;
            case 10:
                noOfDays=31;
                break;
            case 11:
                noOfDays=30;
                break;
            default:
                noOfDays=31;
                break;
        }
        avgdaily=exp/noOfDays;
        inc_exp.add(inc);
        inc_exp.add(exp);
        inc_exp.add(avgdaily);
        inc_exp.add(noTransac);
        inc_exp.add(hsp);
        return inc_exp;
    }
    String getCategory(String m,String y){
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        HashMap<String,Double>set=new HashMap<>(); 
        String cat="";
        for(Transaction i:data){
            String d=formatter.format(i.date);
            String str[]=d.split("-");
            if(str[1].equals(m)&&str[0].equals(y)){
                if(i.type.equals("EXPENSE")){
                    set.put(i.category,set.getOrDefault(i.category,0.0)+i.amount);
                }
            }
        }
        Iterator<Map.Entry<String,Double>>ite=set.entrySet().iterator();
        double h=0.0;
        while(ite.hasNext()){
            Map.Entry<String,Double>entry=ite.next();
            if(entry.getValue()>h){
                cat=entry.getKey();
                h=entry.getValue();
            }
        }
        return cat;
    }
    ArrayList<Transaction> lastFive(){
        ArrayList<Transaction>last5=new ArrayList<>();
        ListIterator<Transaction>ite=data.listIterator(data.size());
        int i=1;
        while(ite.hasPrevious()){
            if(i<=5){
                last5.add(ite.previous());
                i++;
            }
            else{
                break;
            }
        }
        return last5;
    }
}
