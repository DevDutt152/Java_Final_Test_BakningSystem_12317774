package FinalTest;
class Loan
{
    String loanId;
    String loanType;
    double principalAmount;
    double rateOfInterest;
    int timeInYears;
    Loan(String loanId,String loanType,double principalAmount,double rateOfInterest,int timeInYears)
    {
          this.loanId=loanId;
          this.loanType=loanType;
          this.principalAmount=principalAmount;
          this.rateOfInterest=rateOfInterest;
          this.timeInYears=timeInYears;
    }

    double calculateSI()
    {

        return (principalAmount*rateOfInterest*timeInYears)/100;
    }


    double calculateCI()
    {
        double total=principalAmount*Math.pow((1+rateOfInterest/100),timeInYears);
        return total-principalAmount;
    }
}
