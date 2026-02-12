package org.example.Part1.Q9;

class Lab {
    void runExperiment() {
        int voltage = 220; // Effectively final

        class Sensor {
            void read() {
                System.out.println("Reading voltage: " + voltage);
            }
        }

        Sensor s = new Sensor();
        s.read();
    }
}

public class LocalInnerClass {
    public static void main(String[] args) {
        Lab myLab = new Lab();
        myLab.runExperiment();
    }
}

