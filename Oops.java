public class Oops {
    public static void main(String[] args) {
        Ashish a = new Ashish();
        a.eats();
        a.walks();
        a.sleeps();

        Bear b = new Bear();
        b.eatGrass();
        b.eatMeat();
    }
}

class Pen {  //Encapsulation
    int tip;
    String color;

    //Getters
    int getTip(){
        return this.tip;
    }

    String getColor(){
        return this.color;
    }

    //Setters 
    void setTip(int tip){
        this.tip = tip;
    }

    void setColor(String color){
        this.color = color;
    }

    //Constructors

    Pen(){
        //Empty Constructor
    }

    Pen(int tip){
        this.tip = tip;
    }

    Pen(int tip, String color){ // Parameterised Constructor
        this.tip = tip;
        this.color = color;
    }
}

class Student {
    String name;
    int roll;
    int marks[] = new int[3];

    String getName(){
        return this.name;
    }

    int getRoll(){
        return this.roll;
    }

    void getMarks(){
        for(int i = 0; i < marks.length; i++){
            System.out.print(marks[i] + " ");
        }
    }

    void setName(String name){
        this.name = name;
    }

    void setRoll(int roll){
        this.roll = roll;
    }

    Student(){
        //Empty Constructor
    }

    // Student(Student s2){    -------> Shallow Copy
    //     this.name = s2.name;
    //     this.roll = s2.roll;
    //     this.marks = s2.marks;
    // }

    Student(Student s2){     // -----> Deep Copy
        this.name = s2.name;
        this.roll = s2.roll;

        for(int i = 0; i < this.marks.length; i++){
            this.marks[i] = s2.marks[i];
        }
    }
}

abstract class Animal {
    String color;

    void breath(){
        System.out.println("They can breath");
    }

    void eat(){
        System.out.println("eat anything");
    }

    abstract void walk();
}

class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("It swims");
    }

    void eat(){
        System.out.println("eat small fishes");
    }

    void walk(){
        System.out.println("It can't walk");
    }
}

interface Boy {
    void walks();
    void eats();
    void sleeps();
}

class Ashish {
    void walks(){
        System.out.println("He walks");
    }

    void eats(){
        System.out.println("He eats");
    }

    void sleeps(){
        System.out.println("He sleeps");
    }
}

interface carnivore {
    void eatMeat();
}

interface herbivore {
    void eatGrass();
}

class Bear implements carnivore, herbivore{
    public void eatMeat(){
        System.out.println("It eats meat");
    }

    public void eatGrass(){
        System.out.println("It doesn't eat grass");
    }
}