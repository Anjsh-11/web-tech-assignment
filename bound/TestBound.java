package bound;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TestBound {

    public static void main(String[] args) {
        BoundPerson person = new BoundPerson();
        person.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                System.out.println("Property changed: " + evt.getPropertyName()
                        + " from " + evt.getOldValue() + " to " + evt.getNewValue());
            }
        });

        person.setName("Jordan");
        person.setAge(28);

        System.out.println("Final BoundPerson state: " + person.getName() + ", " + person.getAge());
    }
}
