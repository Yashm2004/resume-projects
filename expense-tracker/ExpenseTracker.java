
import java.util.*;

public class ExpenseTracker{

static class Expense{
String category;
double amount;

Expense(String c,double a){
category=c;
amount=a;
}
}

public static void main(String[] args){
Scanner sc=new Scanner(System.in);
List<Expense> list=new ArrayList<>();

while(true){
System.out.println("1 Add Expense 2 View Total 3 Exit");
int ch=sc.nextInt();

if(ch==1){
System.out.print("Category: ");
String c=sc.next();
System.out.print("Amount: ");
double a=sc.nextDouble();
list.add(new Expense(c,a));
}
else if(ch==2){
double sum=0;
for(Expense e:list) sum+=e.amount;
System.out.println("Total = "+sum);
}
else break;
}
}
}
