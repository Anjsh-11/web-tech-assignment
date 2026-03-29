package beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TestBean {

    public static void main(String[] args) {
        Person person = new Person();
        person.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                System.out.println("Property changed: " + evt.getPropertyName()
                        + " from " + evt.getOldValue() + " to " + evt.getNewValue());
            }
        });

        person.setName("Alex");
        person.setAge(30);

        System.out.println("Final Person state: " + person.getName() + ", " + person.getAge());
    }
}
