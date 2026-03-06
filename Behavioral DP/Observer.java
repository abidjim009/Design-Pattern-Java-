import java.util.*;

// Step 1: Observer Interface
interface User {
   void update(String metricName, int value);
}

// Step 2: Subject Interface
interface HealthMetric {
   void subscribe(User user);
   void unsubscribe(User user);
   void notifyUsers();
}

// Step 3: Concrete Metrics

class HeartRate implements HealthMetric {
   private List<User> users = new ArrayList<>();
   private int heartRate;

   public void setHeartRate(int heartRate) {
       this.heartRate = heartRate;
       notifyUsers();
   }

   @Override
   public void subscribe(User user) {
       users.add(user);
   }

   @Override
   public void unsubscribe(User user) {
       users.remove(user);
   }

   @Override
   public void notifyUsers() {
       for (User user : users) {
           user.update("Heart Rate", heartRate);
       }
   }
}

class DailySteps implements HealthMetric {
   private List<User> users = new ArrayList<>();
   private int steps;

   public void setSteps(int steps) {
       this.steps = steps;
       notifyUsers();
   }

   @Override
   public void subscribe(User user) {
       users.add(user);
   }

   @Override
   public void unsubscribe(User user) {
       users.remove(user);
   }

   @Override
   public void notifyUsers() {
       for (User user : users) {
           user.update("Daily Steps", steps);
       }
   }
}

// Step 4: Concrete Observer
class FitUser implements User {
   private String name;

   public FitUser(String name) {
       this.name = name;
   }

   @Override
   public void update(String metricName, int value) {
       System.out.println("[" + name + "] Notification: " + metricName + " updated to " + value);
   }
}

// Step 5: Main Class
public class Observer {
   public static void main(String[] args) {

       // Create metrics
       HeartRate heartRate = new HeartRate();
       DailySteps dailySteps = new DailySteps();

       // Create users
       FitUser user1 = new FitUser("Alice");
       FitUser user2 = new FitUser("Bob");

       // Users subscribe to metrics
       heartRate.subscribe(user1);
       heartRate.subscribe(user2);
       dailySteps.subscribe(user2);

       // Update metrics
       heartRate.setHeartRate(85);
       dailySteps.setSteps(12000);

       // Unsubscribe example
       heartRate.unsubscribe(user2);
       heartRate.setHeartRate(90);
   }
}
