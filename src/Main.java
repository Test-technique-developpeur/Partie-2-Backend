import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Task t1 = new Task("Implémenter page login", "App Web", 2,  false, null);
        Task t2 = new Task("Créer API utilisateurs", "App Web", 1, false, null);
        Task t3 = new Task("Tests unitaires pour login", "App Web", 3, false, null);
        Task t4 = new Task("Déploiement environnement staging", "App Web", 3, false, null);
        Task t5 = new Task("Correction bug formulaire contact", "App Web", 1,false, null);
        Task t6 = new Task("Générer rapports mensuels", "App Web", 2, false, null);

        TaskService service = new TaskService();

        // Bloquer certaines tâches
        service.markBlocked(t1, true, "Client delay");
        service.markBlocked(t3, true, "Dependency");
        service.markBlocked(t5, true, "Review required");

        //All task
        List<Task> taskList = Arrays.asList(t1, t2, t3, t4, t5, t6);

        //Filter task blocked
        List<Task> blockedTasks = TaskService.getBlockedSorted(taskList);

        System.out.println(blockedTasks);
    }
}