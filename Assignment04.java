import java.util.*;
class Assignment04{
	public static void main(String args[]){
		Scanner input=new Scanner (System.in);

    	System.out.println("\n\n-------------------------------------------------------------------------");
        System.out.println("|\t\t\tSALARY INFORMATION SYSTEM\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");

		System.out.println("\t\t[1] Calculate Income Tax");
        System.out.println("\t\t[2] Calculate Annual Bonus");
        System.out.println("\t\t[3] Calculate Loan Amount\n");

		System.out.print("Enter an option to continue > ");
        int option=input.nextInt();
        input.nextLine();
            
           
        switch(option){
		case 1:
		System.out.println("\n\n-------------------------------------------------------------------------");
       	System.out.println("|\t\t\tCalculate Income Tax\t\t\t\t|");
       	System.out.println("-------------------------------------------------------------------------\n");
	       
		System.out.print("Input Employee name\t- ");
       	String name=input.nextLine();
       	System.out.print("Input Employee salary\t- ");
       	double salary=input.nextDouble();
  		double Tax;
  		if (salary<=100000){
		        Tax=0;
		}else if(salary<=141667){
		        Tax=(salary-100000)*0.06;
		}else if(salary<=183333){
			Tax=(41667*0.06)+(salary-141667)*0.12;
		}else if(salary<=225000){
			Tax=(41667*0.06)+(41667*0.12)+(salary-183333)*0.18;
		}else if(salary<=266667){
			Tax=(41667*0.06)+(41667*0.12)+(41667*0.18)+(salary-225000)*0.24;
		}else if(salary<=308333){
			Tax=(41667*0.06)+(41667*0.12)+(41667*0.18)+(41667*0.24)+(salary-266667)*0.30;
		}else{
			Tax=(41667*0.06)+(41667*0.12)+(41667*0.18)+(41667*0.24)+(41667*0.30)+(salary-308333)*0.36;
			}
		System.out.printf("\n\nYou have to pay Income Tax per month:%-5.0f\n\n ",Tax);
        break;
            
        case 2:
        System.out.println("\n\n-------------------------------------------------------------------------");
	    System.out.println("|\t\t\tCalculate Annual Bonus\t\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
	        
		System.out.print("Input Employee name\t- ");
        String BonName=input.nextLine();    
        System.out.print("Input Employee salary\t- ");
        double bonsalary=input.nextDouble();
        double bonus;
        if (bonsalary<100000){
			bonus=5000;
		}else if(bonsalary<199999){
			bonus=bonsalary*0.10;
		}else if(bonsalary<299999){
			bonus=bonsalary*0.15;
		}else if(bonsalary<399999){
			bonus=bonsalary*0.20;
		}else{
			bonus=bonsalary*0.35;
		}
		System.out.println("\n\nAnnual bonus - "+bonus);
		break;
            
        case 3:
        System.out.println("\n\n-------------------------------------------------------------------------");
	    System.out.println("|\t\t\tCalculate Loan Amount\t\t\t\t|");
	    System.out.println("-------------------------------------------------------------------------\n");
	        
        System.out.print("Input Employee name\t- ");
        String Loanname=input.nextLine();
        System.out.print("Input Employee salary\t- ");
        double loansalary=input.nextDouble();
            
        if (loansalary<=50000){
			System.out.println("\t\tYou can not get a loan because your salary lessthan Rs.50 000....\n\n");
		}else{
			System.out.print("Enter number of year : ");
			int years=input.nextInt();
				
			if(years>5){
				System.out.println();
			}else{
				double r=0.15;
				int n=years*12;
				double monthlyInstallment=loansalary*0.60;
				double loanAmount=monthlyInstallment*(1 -(1/Math.pow(1+(r/12),n)))/(r/12);
				loanAmount=Math.round(loanAmount/1000)*1000;
				System.out.printf("\n\nYou can get Loan Amount :%-7.0f\n\n", loanAmount);
			}
		}
									
        break;
            
        default:
        System.out.println("Invalid Option");
   	    break;
	}
	input.close();
    }
}
		

	
           
                     
      
