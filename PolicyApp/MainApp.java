import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {

public static double calculateMaturityValue(double investmentAmount, int yearsInForce) {
return investmentAmount * Math.pow((1 + 0.08), yearsInForce);
}

public static void findHighValuePolicies(List<PolicyHolder> policyList) {
System.out.println("\n--- High Value Policies (Investment > 1,00,000) ---");
boolean found = false;

for (PolicyHolder ph : policyList) {
if (ph.getInvestAmount() > 100000) {
System.out.println("Policy ID: " + ph.getPolicyId());
System.out.println("Name: " + ph.getName());
System.out.println("Investment: " + ph.getInvestAmount());
System.out.println("Years in Force: " + ph.getYearsInForce());
System.out.println("Future Value: " + calculateMaturityValue(ph.getInvestAmount(), ph.getYearsInForce()));
System.out.println("----------------------------------------------");
found = true;
}
}

if (!found) {
System.out.println("No high-value policies found.");
}
}

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);
List<PolicyHolder> policyList = new ArrayList<>();

int choice;

do {
System.out.println("\n===== Policy Holder Management System =====");
System.out.println("1. Add New Policy Holder");
System.out.println("2. Show All Policy Holders with Maturity Value");
System.out.println("3. Show High Value Policies (> 1,00,000)");
System.out.println("4. Exit");
System.out.print("Enter your choice: ");
choice = sc.nextInt();

switch (choice) {

case 1:
sc.nextLine();
System.out.print("Enter Policy ID: ");
String policyId = sc.nextLine();

System.out.print("Enter Name: ");
String name = sc.nextLine();

System.out.print("Enter Investment Amount: ");
double invest = sc.nextDouble();

System.out.print("Enter Years in Force: ");
int years = sc.nextInt();

policyList.add(new PolicyHolder(policyId, name, invest, years));
System.out.println("Policy added successfully!");
break;

case 2:
System.out.println("\n--- All Policy Holders ---");
for (PolicyHolder ph : policyList) {
double fv = calculateMaturityValue(ph.getInvestAmount(), ph.getYearsInForce());
System.out.println("Policy ID: " + ph.getPolicyId());
System.out.println("Name: " + ph.getName());
System.out.println("Investment: " + ph.getInvestAmount());
System.out.println("Years in Force: " + ph.getYearsInForce());
System.out.println("Future Value: " + fv);
System.out.println("----------------------------------------------");
}
break;

case 3:
findHighValuePolicies(policyList);
break;

case 4:
System.out.println("Exiting program...");
break;

default:
System.out.println("Invalid choice! Try again.");
}

} while (choice != 4);

sc.close();
}

}
