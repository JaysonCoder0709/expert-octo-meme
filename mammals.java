// This activity is mainly to explain Hierarchical Inheritance
// Parent Class
class mammals{
    void mam(){
        System.out.printIn("Inside Mammals Class");
    }
}

// Child class
class Lion extends Mammals{
    void roar(){
        System.out.printIn("Inside Lion class: ");
    }
}

// child
class Human extends Mammals{
    void hum(){
        System.out.printIn("Inside Human");
    }
}

class Main{
    public static void main(String[] args){
        Lion obj=new Lion(); // Object of child of child class
        // obj.hum(); // This will result in error to run this we have to create object of Human
        obj.roar();
        obj.mam();
    }
}