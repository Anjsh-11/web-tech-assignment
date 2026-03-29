package beaninfo;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.beans.SimpleBeanInfo;

public class PersonBeanInfo extends SimpleBeanInfo {

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            Class<?> beanClass = Class.forName("beans.Person");
            PropertyDescriptor nameDescriptor = new PropertyDescriptor("name", beanClass, "getName", "setName");
            PropertyDescriptor ageDescriptor = new PropertyDescriptor("age", beanClass, "getAge", "setAge");
            return new PropertyDescriptor[] { nameDescriptor, ageDescriptor };
        } catch (Exception e) {
            e.printStackTrace();
            return new PropertyDescriptor[0];
        }
    }

    public static void main(String[] args) throws Exception {
        BeanInfo info = Introspector.getBeanInfo(Class.forName("beans.Person"));
        System.out.println("Person bean property descriptors:");
        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
            System.out.println("- " + pd.getName());
        }
    }
}
