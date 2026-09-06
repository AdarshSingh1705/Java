package Adarsh.com.Sets_and_Maps.Set_Challenge;

enum Priority { HIGH, MEDIUM, LOW }
enum  Status {IN_QUEUE, ASSIGNED, IN_PROGRESS }

public class Task implements  Comparable<Task> {

    private String project;
    private String description;
    private String assginee;
    private Priority priority;
    private Status status;

    public Task(String project, String description, String assginee, Priority priority, Status status) {
        this.project = project;
        this.assginee = assginee;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public Task( String project, String description,String assginee, Priority priority) {
        this(project, description, assginee, priority,
                assginee == null ? Status.IN_QUEUE : Status.ASSIGNED);
    }

    public Task(String project, String description, Priority priority){
        this(project, description,null,  priority);
    }

    public String getAssginee() {
        return assginee;
    }

    public void setAssginee(String assginee) {
        this.assginee = assginee;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "%-20s %-25s %-10s %-10s %s".formatted(
                project, description, priority, assginee, status);
    }

    @Override
    public int compareTo(Task o) {
        int result = this.project.compareTo(o.project);
        if(result == 0){
            result = this.description.compareTo(o.description);
        }
        return result;
    }


}
