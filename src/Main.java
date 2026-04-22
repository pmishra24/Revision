import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        HashMap<String, List<Job>> jobsForSkill = new HashMap<>();
        List<Job> jobList = new ArrayList<>();
        HashSet<String> skillList = new HashSet<>();

        HashSet<String> skills = new HashSet<>();
        skills.add("C#");
        skills.add(".NET");
        skills.add("Visual Studio");
        Job job1 = new Job("C# Developer", skills, 60000, "Amazon");

        skills = new HashSet<>();
        skills.add("Python");
        skills.add("Django");
        skills.add("Visual Studio");
        Job job2 = new Job("Python Developer", skills, 65000, "Google");

        skills = new HashSet<>();
        skills.add("Java");
        skills.add("Python");
        skills.add("Visual Studio");
        Job job3 = new Job("Java Developer", skills, 67000, "RedClick");

        skills = new HashSet<>();
        skills.add("React");
        skills.add(".NET");
        skills.add("JavaScript");
        Job job4 = new Job("Fullstack Developer", skills, 70000, "Amazon");

        jobList.add(job1);
        jobList.add(job2);
        jobList.add(job3);
        jobList.add(job4);

        for(Job job: jobList){
            skillList.addAll(job.getSkills());
            for(String skill: job.getSkills()) {
                List<Job> temp =  jobsForSkill.getOrDefault(skill, new ArrayList<>());
                temp.add(job);
                jobsForSkill.put(skill, temp);
            }
        }

        String skill = "Visual Studio";
        List<Job> jobArrayList = jobsForSkill.getOrDefault(skill, new ArrayList<>());
        jobArrayList.sort(Comparator.comparing(Job:: getSalary).reversed());

        for(Job job: jobArrayList)
            System.out.println(job.toString());

    }
}