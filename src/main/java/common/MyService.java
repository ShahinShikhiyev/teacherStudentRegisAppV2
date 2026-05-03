package common;

import teacher.entity.Teacher;

public abstract class MyService {

    public abstract void showMenu();

    public abstract Teacher[] initialize();

    public abstract Teacher[] initializeNew(Teacher[] oldTeachers);

    public abstract void update(Teacher[] teachers);

    public abstract void delete(Teacher[] teachers);

    public abstract void find(Teacher[] teachers);

    public abstract void printAll(Teacher[] teachers);

    public abstract Teacher requireAndCreate();
}

