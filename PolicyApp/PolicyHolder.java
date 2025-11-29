public class PolicyHolder {

private String policyId;
private String name;
private double investAmount;
private int yearsInForce;

public PolicyHolder(String policyId, String name, double investAmount, int yearsInForce) {
this.policyId = policyId;
this.name = name;
this.investAmount = investAmount;
this.yearsInForce = yearsInForce;
}

public String getPolicyId() {
return policyId;
}

public String getName() {
return name;
}

public double getInvestAmount() {
return investAmount;
}

public int getYearsInForce() {
return yearsInForce;
}

}
