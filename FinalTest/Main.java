package FinalTest;
import java.util.*;

public class Main
{
    static HashMap<Integer,Customer> customers=new HashMap<Integer,Customer>();
    static ArrayList<Loan> loans=new ArrayList<Loan>();
    static LinkedList<String> transactions=new LinkedList<String>();
    static BankAccount b=new BankAccount();

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("WELCOME TO FINNOVA BANK");

        while(true)
        {
              System.out.println("1.Add Customer");
             System.out.println("2.View Customers");
             System.out.println("3.Create Loan");
            System.out.println("4.Calculate Simple Interest");
            System.out.println("5.Calculate Compound Interest");
            System.out.println("6.Deposit Money");
            System.out.println("7.Withdraw Money");
            System.out.println("8.View Transactions");
            System.out.println("9.Search Customer");
            System.out.println("10.Generate Reports");
             System.out.println("11.Exit");

            int ch=sc.nextInt();

            try
            {
                if(ch==1)
                {
                    System.out.print("Enter Customer ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone=sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    int acc=sc.nextInt();

                    System.out.print("Enter Balance: ");
                    double bal=sc.nextDouble();

                    System.out.print("Enter Salary: ");
                    double sal=sc.nextDouble();

                    Customer c=new Customer(id,name,phone,acc,bal,sal,false);
                    customers.put(id,c);

                    System.out.println("Customer Added");
                }

                else if(ch==2)
                {
                    for(Customer c:customers.values())
                    {
                        c.displayDetails();
                        System.out.println();
                    }
                }

                else if(ch==3)
                {
                    System.out.print("Enter Customer ID: ");
                    int id=sc.nextInt();

                    Customer c=customers.get(id);

                    if(c==null)
                    {
                        System.out.println("Customer not found");
                    }
                    else
                    {
                        sc.nextLine();

                        System.out.print("Enter Loan ID: ");
                        String lid=sc.nextLine();

                        System.out.print("Enter Loan Type: ");
                        String type=sc.nextLine();

                        System.out.print("Enter Principal: ");
                        double p=sc.nextDouble();

                        System.out.print("Enter Rate: ");
                        double r=sc.nextDouble();
                        System.out.print("Enter Time: ");
                        int t=sc.nextInt();

                        double limit=0;

                        if(c.getSalary()<25000)
                        {
                            limit=200000;
                        }
                        else if(c.getSalary()<=50000)
                        {
                            limit=500000;
                        }
                        else
                        {
                            limit=1000000;
                        }

                        if(p>limit)
                        {
                            throw new InvalidLoanException("Loan exceeds limit");
                        }

                        Loan l=new Loan(lid,type,p,r,t);
                        loans.add(l);
                        c.setLoanTaken(true);

                        System.out.println("Loan Created");
                    }
                }
                else if(ch==4)
                {
                    System.out.print("Enter Principal: ");
                    double p=sc.nextDouble();

                    System.out.print("Enter Rate: ");
                    double r=sc.nextDouble();

                    System.out.print("Enter Time: ");
                    int t=sc.nextInt();

                    Loan l=new Loan("x","test",p,r,t);

                    System.out.println("SI = "+l.calculateSI());
                }
                else if(ch==5)
                {
                    System.out.print("Enter Principal: ");
                    double p=sc.nextDouble();

                    System.out.print("Enter Rate: ");
                    double r=sc.nextDouble();

                    System.out.print("Enter Time: ");
                    int t=sc.nextInt();

                    Loan l=new Loan("x","test",p,r,t);

                    System.out.println("CI = "+l.calculateCI());
                }

                else if(ch==6)
                {
                    System.out.print("Enter Customer ID: ");
                    int id=sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amt=sc.nextDouble();

                    Customer c=customers.get(id);

                    if(c!=null)
                    {
                        b.deposit(c,amt);
                        transactions.add("Deposited "+amt);
                        System.out.println("Deposited");
                    }
                }

                else if(ch==7)
                {
                    System.out.print("Enter Customer ID: ");
                    int id=sc.nextInt();

                    System.out.print("Enter Amount: ");
                        double amt=sc.nextDouble();

                       Customer c=customers.get(id);
                    if(c!=null)
                    {
                        b.withdraw(c,amt);
                        transactions.add("Withdraw "+amt);
                        System.out.println("Withdraw done");
                    }
                }
                else if(ch==8)
                {
                    for(String s:transactions)
                    {
                        System.out.println(s);
                    }
                }
                else if(ch==9)
                {
                      System.out.print("Enter Customer ID: ");
                      int id=sc.nextInt();

                    Customer c=customers.get(id);

                    if(c!=null)
                    {
                        c.displayDetails();
                    }
                    else
                    {System.out.println("Not found");
                    }
                }
                else if(ch==10)
                {
                    int total=customers.size();
                      double totalLoan=0;
                    double maxLoan=0;
                    double totalBal=0;

                    for(Loan l:loans)
                    {
                        totalLoan=totalLoan+l.principalAmount;

                        if(l.principalAmount>maxLoan)
                        {
                            maxLoan=l.principalAmount;
                        }
                    }

                    for(Customer c:customers.values())
                    {
                        totalBal=totalBal+c.getBalance();
                    }
                    System.out.println("Total Customers: "+total);
                    System.out.println("Total Loans: "+totalLoan);
                    System.out.println("Highest Loan: "+maxLoan);
                    System.out.println("Total Balance: "+totalBal);
                }
                else if(ch==11)
                {
                    System.out.println("Thank you");
                    break;
                }
                else
                {
                    System.out.println("Invalid choice");
                }
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
            }
        }
    }
}
