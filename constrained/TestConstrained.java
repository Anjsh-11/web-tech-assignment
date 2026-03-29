package constrained;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class TestConstrained {

    public static void main(String[] args) {
        ConstrainedPerson person = new ConstrainedPerson();

        person.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
                System.out.println("Attempting change: " + evt.getPropertyName()
                        + " from " + evt.getOldValue() + " to " + evt.getNewValue());
                if ("age".equals(evt.getPropertyName()) && (int) evt.getNewValue() < 18) {
                    throw new PropertyVetoException("Age must be 18 or older.", evt);
                }
            }
        });

        try {
            person.setAge(21);
            System.out.println("Accepted age: " + person.getAge());

            person.setAge(16);
            System.out.println("This line should not print because change is vetoed.");
        } catch (PropertyVetoException e) {
            System.out.println("Vetoed age change: " + e.getMessage());
        }
    }
}
