package lab5.lab5_dir;

public class Learner {
    protected String name;
    protected String sex;
    protected int age;

    public Learner(){
        this.name = null;
        this.sex = null;
        this.age = 0;
    }

    public Learner(Learner learner){
        this.name = learner.name;
        this.sex = learner.sex;
        this.age = learner.age;
    }

    public Learner(String name, String sex, int age){
        this.name = name;
        this.sex = sex;
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return this.sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
