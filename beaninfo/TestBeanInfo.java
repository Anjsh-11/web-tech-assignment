package beaninfo;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

public class TestBeanInfo {

    public static void main(String[] args) {
        try {
            BeanInfo info = Introspector.getBeanInfo(Class.forName("beans.Person"));
            System.out.println("Testing BeanInfo for beans.Person");
            for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
                System.out.println("Property: " + pd.getName()
                        + ", Read method: " + pd.getReadMethod()
                        + ", Write method: " + pd.getWriteMethod());
            }
        } catch (Exception e) {
            System.out.println("Failed to inspect bean: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
