import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ElevatorSystem{
  private int currentFloor;
  private Queue<Integer> requests;
  private boolean movingUp;
  private boolean running;

  public ElevatorSystem(){
    currentFloor = 1;
    requests = new LinkedList<>();
    movingUp = true;
    running = true;
  }

  public void addRequest(int floor){
    if(floor < 1 || floor > 10){
      System.out.println("Invalid floor. Please request a floor between 1-10.");
    }
    requests.add(floor);
    System.out.println("Request added for floor " + floor);
  }
  private void moveTo(int targetFloor){
    while(currentFloor != targetFloor){
      if(currentFloor<targetFloor){
        currentFloor++;
        movingUp = true;
      }
      else{
        currentFloor--;
        movingUp = false;
      } 
      System.out.println("Elevator at floor " + currentFloor + " (moving " + (movingUp ? "up": "down")+ ")");      
      sleep(700);
    }
    System.out.println("Elevator has arrived at floor " + currentFloor + ".");
    System.out.println("Doors opening...");
    sleep(1000);
    System.out.println("Doors closing...");
    System.out.print("\n> ");
  }
  public void run(){
    System.out.println("=== Elevator Simulation Started ===");
    System.out.println("Current floor: 1");
    System.out.println("Enter a floor number (1-10) anytime to request the elevator.");
    System.out.println("Type 'exit' to shut down.");
    System.out.print("\n> ");

    Scanner scanner = new Scanner(System.in);

    Thread elevatorThread = new Thread(()->{
      while(running){
        if(!requests.isEmpty()){
          int next = requests.poll();
          moveTo(next);
        }
        else{
          sleep(500); //wait and check again later
        }
      }
    });
    elevatorThread.start();

    while(running){
      String input = scanner.nextLine();
      if(input.equalsIgnoreCase("exit")){
        running = false;
        System.out.println("Exiting elevtor system...");
      }else{
        try {
            int floor = Integer.parseInt(input);
            addRequest(floor);
        } catch (NumberFormatException e) {
          System.out.println("Invalid input. Enter a number or 'exit");
        }
      }
    }
    scanner.close();
  }
  public void sleep(int ms){
    try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
  public static void main(String[] args) {
      new ElevatorSystem().run();
  }
}


