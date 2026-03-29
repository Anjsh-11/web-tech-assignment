package beans;
import java.io.Serializable;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyChangeListener;

public class Person implements Serializable {
    private String name;
    private int age;
    private PropertyChangeSupport propertyChangeSupport;

    public Person() {
        propertyChangeSupport = new PropertyChangeSupport(this);
    }

    public String getName() { return name; }
    public void setName(String name) {
        String oldName = this.name;
        this.name = name;
        propertyChangeSupport.firePropertyChange("name", oldName, name);
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        int oldAge = this.age;
        this.age = age;
        propertyChangeSupport.firePropertyChange("age", oldAge, age);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.addPropertyChangeListener(evt -> {
            System.out.println("Property changed: " + evt.getPropertyName() +
                               " from " + evt.getOldValue() + " to " + evt.getNewValue());
        });
        p.setName("Alex");
        p.setAge(25);
        System.out.println("Basic Bean Created: " + p.getName() + ", " + p.getAge());
    }
}