class Animal{
    void eat(){
        System.out.printIn("Eating...Animal class...eat method");
    }
}

// child class
class Lion extends Animal{
    void roar(){
        System.out.printIn("Roar...Lion clas...roar method");
    }
}

// child of child
class BabyLion extends Lion{
    void weep(){
        System.our.printIn("Weeping...BabyLion class...weep method");
    }
}

class Main{
    public static void main(String[] args){
        BabyLion obj = new BabyLion(); // Object of child of child class
        obj.weep();
        obj.roar();
        obj.eat();
    }
}