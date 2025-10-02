import java.util.Objects;

public class Task {
    private Long id;
    private String title;
    private String description;
    private String status;
    private Project project;

    public Task() {
    }

    public Task(Long id, String title, String description, String status, Project project) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.project = project;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id) &&
                Objects.equals(title, task.title) &&
                Objects.equals(description, task.description) &&
                Objects.equals(status, task.status) &&
                Objects.equals(project, task.project);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, status, project);
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', description='" + description +
                "', status='" + status + "', project=" + project.getName() + "}";
    }
}