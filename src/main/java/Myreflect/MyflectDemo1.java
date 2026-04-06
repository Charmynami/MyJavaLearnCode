package Myreflect;


//Class可以获取任意一个类的Class对象
public class MyflectDemo1 {
    /**
     * 获取Class对象
     * 三种方式
     * 1. Class.forName("全类名")
     * 2. 类名.class
     * 3. 对象.getClass()
     */
    public static void main(String[] args) throws ClassNotFoundException {
        // 1. Class.forName("全类名")：全类名：包名+类名
        //最为常用的
        Class clazz1 = Class.forName("Myreflect.student");
        System.out.println(clazz1); // 输出：class Myreflect.student
        // 2. 类名.class
        //更多的当作参数传递使用
        Class clazz2 = student.class;
        System.out.println(clazz2); // 输出：class Myreflect.student
        // 3. 对象.getClass()
        //需要有对应类的对象才可以使用
        //快捷键：ctrl+alt+v：创建变量

        student s = new student();
        Class clazz3 = s.getClass();
        System.out.println(clazz3);
        System.out.println(clazz3 == clazz2);
        System.out.println(clazz3 == clazz1);

    }
}
