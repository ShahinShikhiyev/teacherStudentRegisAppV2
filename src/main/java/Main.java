import common.MyService;
import teacher.service.TeacherService;

public class Main {

    private static final MyService service = new TeacherService();

    public static void main(String[] args) {
        while(true) {
            service.showMenu();
        }
    }
}

