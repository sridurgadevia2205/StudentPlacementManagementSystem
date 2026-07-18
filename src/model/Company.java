package model;
public class Company {

    private int companyId;
    private String companyName;
    private String location;
    private double packageOffered;

    public Company(int companyId, String companyName, String location, double packageOffered) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.location = location;
        this.packageOffered = packageOffered;
    }
    public Company(String companyName, String location, double packageOffered)
    {
        this.companyName = companyName;
        this.location = location;
        this.packageOffered = packageOffered;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public double getPackageOffered() {
        return packageOffered;
    }
    public void setCompanyId(int companyId)
    {
        this.companyId = companyId;
    }

    public void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public void setPackageOffered(double packageOffered)
    {
        this.packageOffered = packageOffered;
    }
}