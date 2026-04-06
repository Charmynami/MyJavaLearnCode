package Myreflect2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;

public class MyReflectDemo {
    public static void main(String[] args) throws Exception {
    /*
           Class类中用于获取构造方法的方法：
           1.Constructor[] getConstructors()：获取所有构造方法
           2.Constructor[] getDeclaredConstructors()：获取所有构造方法，包括私有构造方法
           3.Constructor getConstructor(Class<?>... parameterTypes)：获取单个构造方法
           4.Constructor getDeclaredConstructor(Class<?>... parameterTypes)：获取单个构造方法，包括私有构造方法

            .getDeclaredConstructors();括号中可以不写参数，表示无参构造，
            括号中可以有参数，表示有参构造，参数类型为参数的类的Class对象，并且参数顺序必须一致

           Constructor 类中用于创造对象的方法：
           T newInstance(Object... initargs)：使用指定构造方法创造对象
           setAccessible(boolean flag)：设置是否允许访问，true表示允许访问，false表示不允许访问

     */
        //1.获取Class字节码文件的对象
        Class clazz = Class.forName("Myreflect2.Student");

        //2.获取所有公共的构造方法：就是使用public修饰符修饰的构造方法
        Constructor[] cons = clazz.getConstructors();
        //遍历Constructor[]数组
        //便捷的创建方式：cons.for;
        for (Constructor con : cons) {
            System.out.println(con);
        }
        System.out.println("--------------------------------");
        //3.获取所有构造方法：包括私有的
        Constructor[] cons2 = clazz.getDeclaredConstructors();
        for (Constructor con : cons2) {
            System.out.println(con);
        }
        //4.获取单个构造方法：
        // 使用public修饰的；空参类型
        Constructor con3 = clazz.getConstructor();
        System.out.println(con3);
        System.out.println("--------------------------------");
        //使用private修饰的；带两个参数类型
        Constructor con4 = clazz.getDeclaredConstructor(String.class, int.class);
        System.out.println(con4);
        System.out.println("--------------------------------");

        /*
        获取之后，可以做很多操作：
         */
        //获取构造方法的权限描述符
        //每个权限修饰符都有对应的int值，并且值是2的幂次方，多个权限修饰符的值是多个2的幂次方之和
        int modifiers = con4.getModifiers();
        System.out.println(modifiers);
        //Student s = new Student();//在小括号里面按alt+p 选择参数：会发现选择不了私有的构造方法
        //获取值之后，可以设置是否允许访问

        con4.setAccessible(true);//如果没有这句话，后面newInstance()会报错
        //因为getDeclaredConstructor只是让你看到构造方法，但是不能使用
        //这句话也叫做暴力访问：暴力反射

        Student s = (Student) con4.newInstance("张三", 18);
        System.out.println(s);
        System.out.println("--------------------------------");
        //获取构造方法的参数的方法
        //getParameterTypes()：获取参数的Class对象
        //getParameterCount():获取参数的个数
        //getParameterAnnotations():获取参数的注解：
        //getParameters():获取参数的名称；是一个数组


        //获取所有参数的名称
        Parameter[] con4Parameters = con4.getParameters();
        for (Parameter parameter : con4Parameters) {
            System.out.println(parameter);
        }

        //利用获得的参数名称，创建对象
        Student lisi = (Student) con4.newInstance("lisi", 18);
        System.out.println(lisi);

    }
}
