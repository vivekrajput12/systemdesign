// Strategy Interface
// used inorder avoid redundant code eg.agar Vehicle is class hai aur usmain ek drive method hai tho agar koi class usse extend hoti
//  hai tho vo apna drive class likhegi aur asi kai sari class ban skti hai tho ho skta hai jo drive method vo override kar rhe 
//  ho vo already kisi class ne bana lia ho so that makes it redundant.
//  solution : 

interface MoveStrategy {
    void move();
}

// Concrete Strategies
class DriveStrategy implements MoveStrategy {
    public void move() {
        System.out.println("Moving by driving on the road");
    }
}
class FlyStrategy implements MoveStrategy {
    public void move() {
        System.out.println("Flying through the air");
    }
}
class SailStrategy implements MoveStrategy {
    public void move() {
        System.out.println("Sailing on water");
    }
}

// Context: Vehicle
class Vehicle {
    private MoveStrategy strategy;
    public Vehicle(MoveStrategy strategy) {
        this.strategy = strategy;
    }
    public void setStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
    }
    public void move() {
        strategy.move();
    }
}

// Usage
public class Main {
    public static void main(String[] args) {
        Vehicle car = new Vehicle(new DriveStrategy());
        Vehicle plane = new Vehicle(new FlyStrategy());

        car.move();     // Output: Moving by driving on the road
        plane.move();   // Output: Flying through the air

        // Change move strategy at runtime
        car.setStrategy(new SailStrategy());
        car.move();     // Output: Sailing on water
    }
}
