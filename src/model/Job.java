package model;
public class Job {

    private int jobId;
    private int companyId;
    private String jobRole;
    private double minCgpa;
    private int vacancies;
    private String lastDate;

    public Job(int jobId,
           int companyId,
           String jobRole,
           double minCgpa,
           int vacancies,
           String lastDate)
        {
            this.jobId = jobId;
            this.companyId = companyId;
            this.jobRole = jobRole;
            this.minCgpa = minCgpa;
            this.vacancies = vacancies;
            this.lastDate = lastDate;
        }

    public Job(int companyId,
           String jobRole,
           double minCgpa,
           int vacancies,
           String lastDate)
{
    this.companyId = companyId;
    this.jobRole = jobRole;
    this.minCgpa = minCgpa;
    this.vacancies = vacancies;
    this.lastDate = lastDate;
}

    public int getJobId() {
        return jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getJobRole() {
        return jobRole;
    }

    public double getMinCgpa() {
        return minCgpa;
    }

    public int getVacancies() {
        return vacancies;
    }

    public String getLastDate()
{
    return lastDate;
}

    public void setJobId(int jobId)
{
    this.jobId = jobId;
}

public void setCompanyId(int companyId)
{
    this.companyId = companyId;
}

public void setJobRole(String jobRole)
{
    this.jobRole = jobRole;
}

public void setMinCgpa(double minCgpa)
{
    this.minCgpa = minCgpa;
}

public void setVacancies(int vacancies)
{
    this.vacancies = vacancies;
}

public void setLastDate(String lastDate)
{
    this.lastDate = lastDate;
}

}