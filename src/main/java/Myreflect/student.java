package Myreflect;

public class student {
    public String name;
    public int age;
    //空参数构造
    public student(){
        System.out.println("无参构造");
    }
    public student(String name,int age){
        this.name = name;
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
        return "student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
