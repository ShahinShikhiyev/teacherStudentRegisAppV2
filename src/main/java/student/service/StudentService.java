package student.service;

import common.MyService;
import teacher.entity.Teacher;

public class StudentService extends MyService {

    @Override
    public void showMenu() {

    }

    @Override
    public Teacher[] initialize() {
        return new Teacher[0];
    }

    @Override
    public Teacher[] initializeNew(Teacher[] oldTeachers) {
        return new Teacher[0];
    }

    @Override
    public void update(Teacher[] teachers) {

    }

    @Override
    public void delete(Teacher[] teachers) {

    }

    @Override
    public void find(Teacher[] teachers) {

    }

    @Override
    public void printAll(Teacher[] teachers) {

    }

    @Override
    public Teacher requireAndCreate() {
        return null;
    }
}

