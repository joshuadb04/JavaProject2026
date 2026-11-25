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
        public void setTime(long newTime){
            currentTime = newTime;
        }

        public double getTime(){
            return currentTime;
        }
    }
