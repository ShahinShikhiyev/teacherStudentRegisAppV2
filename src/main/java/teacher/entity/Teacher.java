package teacher.entity;

import common.Person;

public class Teacher extends Person {

    private String name;

    private String surname;

    private Integer age;
    //Burada Integer ve Double null deyeri ala biler. Ancaq int ve double olsaydi null ola bilmezdi.
    private Double salary;

    public String getName() {
        return name;
    }

    public Teacher setName(String name) {
        this.name = name;
        return this;
    }

    public String getSurname() {
        return surname;
    }

    public Teacher setSurname(String surname) {
        this.surname = surname;
        return this;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {//girilen melumatlari neticede gosterir
        return name+" "+surname+" "+age+" "+salary;
    }
}


