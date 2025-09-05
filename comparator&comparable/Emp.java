
import java.util.*;

public class Emp {
    int empNo;
    String name;
    float salary;

    Emp(int empNo,String name,float salary){
        this.empNo = empNo;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {     
        return empNo+" "+name+" "+salary;
    }
}

class EmpNoComparator implements Comparator<Emp>{

        public int compare(Emp e1,Emp e2){
            return Integer.compare(e1.empNo,e2.empNo); 
        }
    // public int compare(Emp e1, Emp e2){
    //     if(e1.empNo > e2.empNo)
    //         return 1;
    //     else if (e1.empNo < e2.empNo)
    //         return -1;
    //     else
    //         return 0;
    // }
}

class NameComparator implements Comparator<Emp>{
    public int compare(Emp e1,Emp e2){
        return e1.name.compareTo(e2.name); //why compareTo instead of writing method manualyy   string1.compairTo(string2);
    }
}

class SalaryComparator implements Comparator<Emp>{
    public int compare(Emp e1, Emp e2){
        if(e1.salary > e2.salary){
            return 1;
        }
        else if (e1.salary < e2.salary){
            return -1;
        }
        else return 0;
    }
}

class Demo {
    public static void main(String[] args) {
        Emp e1 = new Emp(102, "aaa",13f);  
        Emp e2 = new Emp(103, "bbb", 10f);
        Emp e3 = new Emp(101, "ccc", 9f);
        
        ArrayList<Emp> al = new ArrayList<>();
        al.add(e1);
        al.add(e2);
        al.add(e3);
        System.out.println(al);

        Collections.sort(al,new EmpNoComparator()); //Collections.sort calls TimSort (Java’s default sorting algorithm).
        System.out.println(al);
        Collections.sort(al,new NameComparator());
        System.out.println(al);
        Collections.sort(al,new SalaryComparator());
        System.out.println(al);
    }   
}

