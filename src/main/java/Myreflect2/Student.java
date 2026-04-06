package Myreflect2;

public class Student {
    public String name;
    public int age;
    //构造方法
    public Student(){
        System.out.println("无参构造");
    }
    private Student(String name,int age){
        this.name = name;
        this.age = age;
    }
    public Student(String name){
        this.name = name;
    }
    protected Student(int age){
        this.age = age;
    }

    //get,set方法

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    //toString方法
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
