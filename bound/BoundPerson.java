package bound;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

public class BoundPerson implements Serializable {
    private String name;
    private int age;
    private final PropertyChangeSupport changeSupport;

    public BoundPerson() {
        changeSupport = new PropertyChangeSupport(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        String oldName = this.name;
        this.name = name;
        changeSupport.firePropertyChange("name", oldName, name);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        int oldAge = this.age;
        this.age = age;
        changeSupport.firePropertyChange("age", oldAge, age);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }

    public static void main(String[] args) {
        BoundPerson person = new BoundPerson();
        person.addPropertyChangeListener(event -> {
            System.out.println("Property changed: " + event.getPropertyName()
                + " from " + event.getOldValue() + " to " + event.getNewValue());
        });

        person.setName("Jordan");
        person.setAge(28);
        System.out.println("Final state: " + person.getName() + ", " + person.getAge());
    }
}
