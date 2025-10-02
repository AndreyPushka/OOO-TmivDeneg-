import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Добавлено в основной ветке - улучшения
    // Добавлено в конфликтной ветке - новая функциональность
    private static List<Employee> employees = new ArrayList<>();
    private static List<Project> projects = new ArrayList<>();
    private static List<Task> tasks = new ArrayList<>();
    private static ITCompanyService itCompanyService = new ITCompanyService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeTestData();
        showMainMenu();
    }

    private static void initializeTestData() {
        // Создаем тестовые сотрудников
        employees.add(new Employee(1L, "Иван", "Иванов", "Разработчик"));
        employees.add(new Employee(2L, "Мария", "Петрова", "Тестировщик"));
        employees.add(new Employee(3L, "Алексей", "Сидоров", "Разработчик"));
        employees.add(new Employee(4L, "Елена", "Кузнецова", "Менеджер проектов"));
        employees.add(new Employee(5L, "Дмитрий", "Васильев", "Тестировщик"));

        // Создаем тестовые проекты
        Project websiteProject = new Project(1L, "Корпоративный сайт", "Разработка корпоративного сайта компании");
        Project mobileAppProject = new Project(2L, "Мобильное приложение", "Разработка мобильного приложения для iOS и Android");
        Project internalSystemProject = new Project(3L, "Внутренняя система", "Система для управления внутренними процессами");

        projects.add(websiteProject);
        projects.add(mobileAppProject);
        projects.add(internalSystemProject);

        // Создаем тестовые задачи
        tasks.add(new Task(1L, "Дизайн главной страницы", "Создать дизайн главной страницы сайта", "В работе", websiteProject));
        tasks.add(new Task(2L, "Бэкенд разработка", "Разработать серверную часть API", "Завершена", websiteProject));
        tasks.add(new Task(3L, "Тестирование функционала", "Протестировать основные функции приложения", "Новая", mobileAppProject));
        tasks.add(new Task(4L, "UI разработка", "Разработать пользовательский интерфейс", "В работе", mobileAppProject));
        tasks.add(new Task(5L, "Интеграция с БД", "Настроить интеграцию с базой данных", "Новая", internalSystemProject));
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== СИСТЕМА УПРАВЛЕНИЯ IT-КОМПАНИЕЙ ===");
            System.out.println("1. Просмотреть всех сотрудников");
            System.out.println("2. Просмотреть все проекты");
            System.out.println("3. Просмотреть все задачи");
            System.out.println("4. Поиск задач по проекту");
            System.out.println("5. Фильтрация сотрудников по должности");
            System.out.println("6. Добавить нового сотрудника");
            System.out.println("7. Добавить новый проект");
            System.out.println("8. Добавить новую задачу");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            switch (choice) {
                case 1:
                    showAllEmployees();
                    break;
                case 2:
                    showAllProjects();
                    break;
                case 3:
                    showAllTasks();
                    break;
                case 4:
                    searchTasksByProject();
                    break;
                case 5:
                    filterEmployeesByPosition();
                    break;
                case 6:
                    addNewEmployee();
                    break;
                case 7:
                    addNewProject();
                    break;
                case 8:
                    addNewTask();
                    break;
                case 0:
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void showAllEmployees() {
        System.out.println("\n=== ВСЕ СОТРУДНИКИ ===");
        if (employees.isEmpty()) {
            System.out.println("Сотрудников нет.");
            return;
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee employee = employees.get(i);
            System.out.printf("%d. %s %s - %s%n",
                    i + 1, employee.getFirstName(), employee.getLastName(), employee.getPosition());
        }
    }

    private static void showAllProjects() {
        System.out.println("\n=== ВСЕ ПРОЕКТЫ ===");
        if (projects.isEmpty()) {
            System.out.println("Проектов нет.");
            return;
        }

        for (int i = 0; i < projects.size(); i++) {
            Project project = projects.get(i);
            System.out.printf("%d. %s - %s%n",
                    i + 1, project.getName(), project.getDescription());
        }
    }

    private static void showAllTasks() {
        System.out.println("\n=== ВСЕ ЗАДАЧИ ===");
        if (tasks.isEmpty()) {
            System.out.println("Задач нет.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.printf("%d. %s - %s (Проект: %s, Статус: %s)%n",
                    i + 1, task.getTitle(), task.getDescription(),
                    task.getProject().getName(), task.getStatus());
        }
    }

    private static void searchTasksByProject() {
        System.out.println("\n=== ПОИСК ЗАДАЧ ПО ПРОЕКТУ ===");
        System.out.println("Доступные проекты:");

        for (int i = 0; i < projects.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, projects.get(i).getName());
        }

        System.out.print("Выберите проект (номер): ");
        int projectChoice = scanner.nextInt() - 1;
        scanner.nextLine();

        if (projectChoice < 0 || projectChoice >= projects.size()) {
            System.out.println("Неверный выбор проекта!");
            return;
        }

        Project selectedProject = projects.get(projectChoice);
        List<Task> filteredTasks = itCompanyService.getTasksByProject(tasks, selectedProject);

        System.out.println("\n=== ЗАДАЧИ В ПРОЕКТЕ '" + selectedProject.getName() + "' ===");
        if (filteredTasks.isEmpty()) {
            System.out.println("Задач в этом проекте нет.");
        } else {
            for (Task task : filteredTasks) {
                System.out.printf("- %s: %s (Статус: %s)%n",
                        task.getTitle(), task.getDescription(), task.getStatus());
            }
        }
    }

    private static void filterEmployeesByPosition() {
        System.out.println("\n=== ФИЛЬТРАЦИЯ СОТРУДНИКОВ ПО ДОЛЖНОСТИ ===");
        System.out.print("Введите должность для поиска: ");
        String position = scanner.nextLine();

        List<Employee> filteredEmployees = itCompanyService.filterEmployeesByPosition(employees, position);

        System.out.println("\n=== СОТРУДНИКИ С ДОЛЖНОСТЬЮ '" + position + "' ===");
        if (filteredEmployees.isEmpty()) {
            System.out.println("Сотрудников с такой должностью нет.");
        } else {
            for (Employee employee : filteredEmployees) {
                System.out.printf("- %s %s%n", employee.getFirstName(), employee.getLastName());
            }
        }
    }

    private static void addNewEmployee() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОГО СОТРУДНИКА ===");

        System.out.print("Введите имя: ");
        String firstName = scanner.nextLine();

        System.out.print("Введите фамилию: ");
        String lastName = scanner.nextLine();

        System.out.print("Введите должность: ");
        String position = scanner.nextLine();

        Long newId = (long) (employees.size() + 1);
        Employee newEmployee = new Employee(newId, firstName, lastName, position);
        employees.add(newEmployee);

        System.out.println("Сотрудник '" + firstName + " " + lastName + "' успешно добавлен!");
    }

    private static void addNewProject() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОГО ПРОЕКТА ===");

        System.out.print("Введите название проекта: ");
        String name = scanner.nextLine();

        System.out.print("Введите описание проекта: ");
        String description = scanner.nextLine();

        Long newId = (long) (projects.size() + 1);
        Project newProject = new Project(newId, name, description);
        projects.add(newProject);

        System.out.println("Проект '" + name + "' успешно добавлен!");
    }

    private static void addNewTask() {
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВОЙ ЗАДАЧИ ===");

        System.out.print("Введите название задачи: ");
        String title = scanner.nextLine();

        System.out.print("Введите описание задачи: ");
        String description = scanner.nextLine();

        System.out.print("Введите статус задачи: ");
        String status = scanner.nextLine();

        System.out.println("Выберите проект:");
        for (int i = 0; i < projects.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, projects.get(i).getName());
        }

        System.out.print("Номер проекта: ");
        int projectChoice = scanner.nextInt() - 1;
        scanner.nextLine();

        if (projectChoice < 0 || projectChoice >= projects.size()) {
            System.out.println("Неверный выбор проекта!");
            return;
        }

        Long newId = (long) (tasks.size() + 1);
        Task newTask = new Task(newId, title, description, status, projects.get(projectChoice));
        tasks.add(newTask);

        System.out.println("Задача '" + title + "' успешно добавлена!");
    }
}