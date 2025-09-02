public class Person implements INamed{

    private int age;
    private float size;
    private String name;


    public Person(int age, float size, String name) {
        this.age = age;
        this.size = size;
        this.name = name;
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

    public void setAge(int age) {
        this.age = age;
    }

    public float getSize() {
        return size;
    }

    public void setSize(float size) {
        this.size = size;
    }

    private void printAge(){
        System.out.println("Age: " + age);
    }

    private void printSize(){
        System.out.println("Size: " + size);
    }

    private void printName(){
        System.out.println("Name: " + name);
    }

    private StringBuffer concatenateString (){
        StringBuffer sb = new StringBuffer();
        sb.append("Son nom est : ");
        sb.append(name);
        sb.append("\nAge est : ");
        sb.append(age);
        sb.append("\nSize est : ");
        sb.append(size);
        return sb;
    }

    public void print(){
        System.out.println(concatenateString());
    }




}
