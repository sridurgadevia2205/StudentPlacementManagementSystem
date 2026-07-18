package dashboard;

import java.util.Scanner;

import dao.ApplicationDAO;
import dao.CompanyDAO;
import dao.JobDAO;
import model.Company;
import model.Job;

public class AdminDashboard {

    private Scanner sc;
    private CompanyDAO companyDAO;
    private JobDAO jobDAO;
    private ApplicationDAO applicationDAO;

    public AdminDashboard() {
        sc = new Scanner(System.in);
        companyDAO = new CompanyDAO();
        jobDAO = new JobDAO();
        applicationDAO = new ApplicationDAO();
    }

    public void showMenu() {

    int adminChoice;

    do {

        // Entire admin menu goes here
        

                    do
                    {
                        System.out.println("\n========== ADMIN DASHBOARD ==========");
                        System.out.println("1. Add Company");
                        System.out.println("2. View Companies");
                        System.out.println("3. Delete Company");
                        System.out.println("4. Add Job");
                        System.out.println("5. Update Application Status");
                        System.out.println("6. Placement Statistics");
                        System.out.println("7. Logout");

                        System.out.print("Enter Choice : ");
                        adminChoice = sc.nextInt();

                        switch(adminChoice)
                        {
                            case 1:

                                sc.nextLine();

                                System.out.print("Enter Company Name : ");
                                String companyName = sc.nextLine();

                                System.out.print("Enter Location : ");
                                String location = sc.nextLine();

                                System.out.print("Enter Package : ");
                                double packageOffered = sc.nextDouble();

                                Company company = new Company(companyName, location, packageOffered);


                                companyDAO.addCompany(company);

                                break;

                            case 2:

                                companyDAO.viewCompanies();

                                break;
                            case 3:

                                System.out.print("\nEnter Company ID : ");

                                int companyId = sc.nextInt();

                                companyDAO.deleteCompany(companyId);

                                break;

                            case 4:

                                System.out.print("\nEnter Company ID : ");
                                int jobCompanyId = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter Job Role : ");
                                String jobRole = sc.nextLine();

                                System.out.print("Enter Minimum CGPA : ");
                                double minCgpa = sc.nextDouble();

                                System.out.print("Enter Vacancies : ");
                                int vacancies = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter Last Date (YYYY-MM-DD) : ");
                                String lastDate = sc.nextLine();

                                Job job = new Job(jobCompanyId,
                                                jobRole,
                                                minCgpa,
                                                vacancies,
                                                lastDate);

                                jobDAO.addJob(job);

                                break;
                            case 5:

                                System.out.print("\nEnter Application ID : ");
                                int applicationId = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter New Status (Applied/Shortlisted/Rejected/Selected) : ");
                                String status = sc.nextLine();

                                if (status.equalsIgnoreCase("Applied") ||
                                    status.equalsIgnoreCase("Shortlisted") ||
                                    status.equalsIgnoreCase("Rejected") ||
                                    status.equalsIgnoreCase("Selected")) {

                                    applicationDAO.updateApplicationStatus(applicationId, status);

                                } else {

                                    System.out.println("Invalid Status!");
                                }

                                break;

                            case 6:

                                applicationDAO.placementStatistics();

                                break;

                            case 7:

                                System.out.println("Logging Out...");
                                break;

                            default:

                                System.out.println("Invalid Choice!");
                        }

                    }
                    while(adminChoice != 7);

    } while (adminChoice != 7);

}

}