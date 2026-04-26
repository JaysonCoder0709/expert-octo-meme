// this activity is mainly to understand the concept of inheritance
// Parent Class
class Parent
{
    int age,id;
    String name;
    void naming(String name)
    {
        System.out.printIn("Name: "+ name);
    }
}

// Child Class
class Child extends Parent{
    void ageN(int age)
    {
        System.out.printIn("Age of student is: " + age);
    }
}

class Main
{
    public static boid main(String[] er)
    {
        Child s= new Child(); // Creating object of child class
        s.naming("Ashish");
        s.ageN(14);
    }
}