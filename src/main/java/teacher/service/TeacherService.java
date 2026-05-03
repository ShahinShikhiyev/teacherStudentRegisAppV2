package teacher.service;

import common.MyService;
import common.Db;
import teacher.entity.Teacher;

import java.util.Scanner;

public class TeacherService extends MyService {

    public void foo() {
        System.out.println("hello in Teacher");
    }

    @Override
    public void showMenu(){
        System.out.println("Hansi emeliyyati etmek isteyirsiniz");
        System.out.println( "0. Muellimleri ilk defe yaratmaq \n" +
                "1. Creat new \n" +
                "2. Update \n" +
                "3. Delete \n" +
                "4. Search \n" +
                "5. Show all");

        int action = new Scanner(System.in).nextInt();

        if (action == 0){
            Db.teachers = initialize();
        }else if (action == 1){
            Db.teachers = initializeNew(Db.teachers);
        }else if (action == 2){
            update(Db.teachers);
        }else if (action == 3){
            delete(Db.teachers);
        } else if (action == 4) {
            find(Db.teachers);
        } else if (action == 5) {
            printAll(Db.teachers);
        }
    }

    @Override
    public Teacher[] initialize(){
        System.out.println("nece nefer muellim qeydiyyat edeceksiniz?");
        int count = new Scanner(System.in).nextInt();

        Teacher[] teachers = new Teacher[count];

        for(int i = 0;i<count;i++) {
            System.out.println("Qeydiyyat nomresi:"+(i+1));
            teachers[i] = requireAndCreate();
        }

        printAll(teachers);

        return teachers;
    }

    @Override
    public Teacher[] initializeNew(Teacher[] oldTeachers) {
        System.out.println("nece nefer yaratmaq isteyirsiniz?");
        int additionalCount = new Scanner(System.in).nextInt();
        Teacher[] newTeachers = new Teacher[oldTeachers.length+additionalCount];
        for (int i=0;i<oldTeachers.length;i++){
            newTeachers[i] = oldTeachers[i];
        }

        for (int i = oldTeachers.length;i< newTeachers.length;i++){
            newTeachers[i] = requireAndCreate();
        }
        return newTeachers;
    }

    @Override
    public void update(Teacher[] teachers){
        System.out.println("Necenci muellimi yenilemek isteyirsiniz?");
        int updateIndex = new Scanner(System.in).nextInt();
        Teacher teacher = teachers[updateIndex-1];
        System.out.println("Hansi xanani update etmek isteyirsen(name,surname,age,salary)");
        String updateField = new Scanner(System.in).nextLine();
        if (updateField.equals("name")){
            System.out.println("adini daxil edim:");
            teacher.setName(new Scanner(System.in).nextLine());
        }else if (updateField.equals("surname")){
            System.out.println("soyadini daxil edim:");
            teacher.setSurname(new Scanner(System.in).nextLine());
        }else if (updateField.equals("age")){
            System.out.println("Yasini daxil edim:");
            teacher.setAge(new Scanner(System.in).nextInt());
        }else if (updateField.equals("salary")){
            System.out.println("Maasini daxil edim:");
            teacher.setSalary(new Scanner(System.in).nextDouble());
        }
    }

    @Override
    public void delete(Teacher[] teachers) {
        System.out.println("Necenci muellimi silmek isteyirsen?");
        int DeleteTeacher = new Scanner(System.in).nextInt();
        teachers[DeleteTeacher-1] = null;
    }

    @Override
    public void find(Teacher[] teachers) {
        System.out.println("Axtarmaq istediyiniz muellimin adini ve ya soyadini daxil edin:");
        String text = new Scanner(System.in).nextLine();
        for (int i=0;i< teachers.length;i++){
            Teacher t = teachers[i];
            if (t==null) continue;
            if (t.getName().equals(text) || t.getSurname().equals(text)){
                System.out.println(t);
            }
        }
    }

    @Override
    public void printAll(Teacher[] teachers){
        System.out.println("Qeydiyyatdan kecen muellimler:");
        for (int i =0;i< teachers.length;i++){
            if (teachers[i]==null) continue;
            System.out.println(teachers[i]);
        }
    }

    @Override
    public Teacher requireAndCreate() {
        Teacher teacher = new Teacher();

        System.out.println("Muellimin adini daxil edin:");
        teacher.setName(new Scanner(System.in).nextLine());

        System.out.println("Muellimin soyadini daxil edin:");
        teacher.setSurname(new Scanner(System.in).nextLine());

        System.out.println("Muellimin yasini daxil edin:");
        teacher.setAge(new Scanner(System.in).nextInt());

        System.out.println("Muellimin maasini daxil edin:");
        teacher.setSalary(new Scanner(System.in).nextDouble());

        return teacher;
    }
}

