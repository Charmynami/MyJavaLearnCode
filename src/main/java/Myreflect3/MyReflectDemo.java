package Myreflect3;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public class MyReflectDemo {
    public static void main(String[] args)throws  Exception {
        /*
        Class类中获取成员变量的方法：
        1.Field[] getFields()：获取所有公共成员变量
        2.Field[] getDeclaredFields()：获取所有成员变量，包括私有成员变量
        3.Field getField(String name)：获取单个成员变量
        4.Field getDeclaredField(String name)：获取单个成员变量，包括私有成员变量
        5.Field setAccessible(boolean flag)：设置是否允许访问，true表示允许访问，false表示不允许访问
         */
        //1.获取Class字节码文件的对象
        Class clazz = Class.forName("Myreflect3.Student");
        //2.获取所有公共成员变量
        Field[] fields = clazz.getFields();
        for (Field field : fields) {
            System.out.println(field);
        }
        System.out.println("--------------------------------");
        //3.获取所有成员变量
        Field[] declaredFields = clazz.getDeclaredFields();
        for (Field declaredField : declaredFields) {
            System.out.println(declaredField);
        }
        System.out.println("--------------------------------");
        //4.获取单个成员变量
        Field gender = clazz.getField("gender");
        System.out.println(gender);
        //5.获取单个成员变量，包括私有成员变量
        Field age = clazz.getDeclaredField("age");
        System.out.println(age);
        //6.通过获取的成员变量获取对应的修饰符
        int modifiers = age.getModifiers();
        System.out.println(modifiers);
        //7.通过获取的成员变量获取对应的变量名
        String name = age.getName();
        System.out.println(name);
        //8.通过获取的成员变量获取对应的数据 类型
        Class type = age.getType();
        System.out.println(type);
        //9.通过获取的成员变量设置对应的值
        //需要有对应的对象
        Student s = new Student("wangwu", 23, "nan");
        //需要设置允许访问
        age.setAccessible(true);

        Object value = age.get(s);
        System.out.println(value);

        //10.通过获取的成员变量修改对应的值
        age.set(s, 18);
        System.out.println(s);
        gender.set(s, "nv");
        System.out.println(s);
        //11.通过获取的成员变量获取对应的注解
        Annotation[] annotations = age.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println(annotation);
        }
        System.out.println("--------------------------------");
    }
}
