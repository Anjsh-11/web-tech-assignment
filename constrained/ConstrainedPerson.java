package constrained;

import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;

public class ConstrainedPerson implements Serializable {
    private String name;
    private int age;
    private final VetoableChangeSupport vetoSupport;

    public ConstrainedPerson() {
        vetoSupport = new VetoableChangeSupport(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws PropertyVetoException {
        int oldAge = this.age;
        vetoSupport.fireVetoableChange("age", oldAge, age);
        this.age = age;
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        vetoSupport.addVetoableChangeListener(listener);
    }

    public void removeVetoableChangeListener(VetoableChangeListener listener) {
        vetoSupport.removeVetoableChangeListener(listener);
    }

    public static void main(String[] args) {
        ConstrainedPerson person = new ConstrainedPerson();

        person.addVetoableChangeListener(event -> {
            if ("age".equals(event.getPropertyName()) && (int) event.getNewValue() < 18) {
                throw new PropertyVetoException("Age must be 18 or older.", event);
            }
        });

        try {
            person.setAge(21);
            System.out.println("Accepted age: " + person.getAge());
            person.setAge(16);
        } catch (PropertyVetoException e) {
            System.out.println("Vetoed age change: " + e.getMessage());
        }
    }
}
