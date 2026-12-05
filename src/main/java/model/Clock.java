package model;

public class Clock {
        private static Clock instance;
        private double currentTime;

        private Clock() {

        }

        public static Clock getInstance() {
            if (instance == null) {
                instance = new Clock();
            }
            return instance;
        }
        public void setTime(double newTime){
            currentTime = newTime;
        }

        public double getTime(){
            return currentTime;
        }

        public void resetTime(){currentTime = 0.0;}
    }
