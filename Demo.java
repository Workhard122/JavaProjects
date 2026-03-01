
class Person {
    private int age;
    private String name;

    public Person(String n, int a){
        this.age = a;
        this.name = n;
    }

    @Override
    public String toString() {
        return "name is: " + this.name + " age is " + this.age;
    }
}

class Demo {
    public static void main(String args[]){
        Person nasser = new Person("Nasser", 29);
        System.out.println(nasser);
    }
}