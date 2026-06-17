package src;

import java.util.Random;

import static src.Main.DISTANCE;
import static src.Main.STEP;

public class Car implements Runnable {
    private String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        int runDistance = 0;
        long startTime = System.currentTimeMillis();

        while (runDistance < DISTANCE) {
            try {
                Thread.sleep(1000);

                int speed = (new Random().nextInt(20));
//                System.out.println("Speed of " + this.name + "= " + speed);

                runDistance += speed;
                String log = "|";

                int percentTravel = (runDistance * 100) / DISTANCE;

                for (int i = 0; i < DISTANCE; i += STEP) {
                    if (percentTravel >= i + STEP) {
                        log += "=";
                    } else if (percentTravel >= i && percentTravel < i + STEP) {
                        log += "o";
                    } else {
                        log += "-";
                    }
                }
                log += "|";
                System.out.println("Car " + this.name + ": " + log + " " + Math.min(DISTANCE, runDistance) + "KM");

            } catch (InterruptedException e) {
                System.out.println("Car " + this.name + " is broken...");
                break;
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Car " + this.name + " Finish in " + (endTime - startTime) / 1000 + "s");
    }
}
