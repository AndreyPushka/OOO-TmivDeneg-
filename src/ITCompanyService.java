import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ITCompanyService {

    // Поиск задач по проекту
    public List<Task> getTasksByProject(List<Task> tasks, Project project) {
        return tasks.stream()
                .filter(task -> task.getProject().equals(project))
                .collect(Collectors.toList());
    }

    // Фильтрация сотрудников по должности
    public List<Employee> filterEmployeesByPosition(List<Employee> employees, String position) {
        return employees.stream()
                .filter(employee -> employee.getPosition().equalsIgnoreCase(position))
                .collect(Collectors.toList());
    }
}