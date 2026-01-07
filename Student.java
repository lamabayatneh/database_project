package application;

import javafx.beans.property.*;

public class Student implements Comparable<Student> {
    private final StringProperty name;
    private final IntegerProperty age;
    private final StringProperty id;
    private final DoubleProperty avg;

    public Student(String name, int age, String id, double avg) {
        this.name = new SimpleStringProperty(name);
        this.age = new SimpleIntegerProperty(age);
        this.id = new SimpleStringProperty(id);
        this.avg = new SimpleDoubleProperty(avg);
    }

    // Property Getters
    public StringProperty nameProperty() {
        return name;
    }

    public IntegerProperty ageProperty() {
        return age;
    }

    public StringProperty idProperty() {
        return id;
    }

    public DoubleProperty avgProperty() {
        return avg;
    }

    // Regular Getters
    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public int getAge() {
        return age.get();
    }

    public void setAge(int age) {
        this.age.set(age);
    }

    public String getId() {
        return id.get();
    }

    public void setId(String id) {
        this.id.set(id);
    }

    public double getAvg() {
        return avg.get();
    }

    public void setAvg(double avg) {
        this.avg.set(avg);
    }

    

    @Override
    public int compareTo(Student o) {
        return Integer.compare(this.age.get(), o.age.get());
    }

}
