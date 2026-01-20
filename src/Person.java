public class Person {
    String name;
    int age;
    String job;
    int score;

    public Person(String name, int age, String job, int score) {
        this.name = name;
        this.age = age;
        this.job = job;
        this.score = score;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person p = (Person) o;
        return age == p.age && name.equals(p.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }

    @Override
    public String toString() {
        return name + "(" + age + ", " + job + ", " + score + ")";
    }
}
