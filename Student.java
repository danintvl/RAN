public class Student extends Person {
    String formation;
    public Student(int age, float size, String name) {
        super(age, size, name);
    }

    public String getFormation() {
        return formation;
    }

    public void setFormation(String formation) {
        this.formation = formation;
    }

    public Student(int age, float size, String name, String formation) {
        super(age, size, name);
        this.formation = formation;
    }


}
