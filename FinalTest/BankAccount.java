package FinalTest;
class BankAccount
{
    public void deposit(Customer c,double amount) throws InvalidAmountException
    {
        if(amount<0)
        {
            throw new InvalidAmountException("Invalid amount");
        }
         c.setBalance(c.getBalance()+amount);
    }
    public void withdraw(Customer c,double amount) throws InvalidAmountException,InsufficientBalanceException
    {
        if(amount<0)
        {
            throw new InvalidAmountException("Invalid amount");
        }

        if(amount>c.getBalance())
        {
            throw new InsufficientBalanceException("No balance");
        }
        c.setBalance(c.getBalance()-amount);
    }
    public double checkBalance(Customer c)
    {
        return c.getBalance();
    }
}