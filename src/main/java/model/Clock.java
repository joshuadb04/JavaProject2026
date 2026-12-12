package model;

/**
 * Represents the simulation clock.
 * Uses the Singleton pattern to ensure that only one clock instance exists.
 */
public class Clock {

    /** The single instance of the Clock class. */
    private static Clock instance;

    /** The current simulation time. */
    private double currentTime;

    /**
     * Private constructor to prevent creating multiple Clock instances.
     */
    private Clock() {
    }

    /**
     * Returns the single instance of the Clock class.
     *
     * @return the Clock instance
     */
    public static Clock getInstance() {
        if (instance == null) {
            instance = new Clock();
        }
        return instance;
    }

    /**
     * Updates the current simulation time.
     *
     * @param newTime the new simulation time
     */
    public void setTime(double newTime) {
        currentTime = newTime;
    }

    /**
     * Returns the current simulation time.
     *
     * @return the current simulation time
     */
    public double getTime() {
        return currentTime;
    }
}