import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class Job {
    private static long job_id = 1;
    private long id;
    private String company;
    private String tittle;
    private HashSet<String> skills;
    private int salary;

    public long getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public HashSet<String> getSkills() {
        return skills;
    }

    public String getTittle() {
        return tittle;
    }

    public String getCompany() {
        return company;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setSkills(HashSet<String> skills) {
        this.skills = skills;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Job(String tittle, HashSet<String> skills, int salary, String company){
        this.setId(job_id++);
        this.setTittle(tittle);
        this.setSalary(salary);
        this.setSkills(skills);
        this.setCompany(company);
    }

    public String toString(){
        return "Id " + this.getId() + ", Company: " + this.getCompany() + ", Title: " + this.getTittle()
                + ", Salary: " + this.getSalary();
    }

    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Job)) return false;
        return ((Job) o).getId() == this.getId();
    }

    public int hashcode(Long id){
        return Long.hashCode(id);
    }
}
