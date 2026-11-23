# Model Development – Getting Started

NOTE: Both model developers can refer to the modules (Jarkko's) and own assignments for:
- [1.1_Introduction_to_Simulation](https://github.com/jacquesbergelius/PP-CourseMaterial/blob/master/1.1_Introduction_to_Simulation.md)
- [1.2_Three_Phase_Simulation](https://github.com/jacquesbergelius/PP-CourseMaterial/blob/master/1.2_Three_Phase_Simulation.md)
- [1.3_Probability_Distributions](https://github.com/jacquesbergelius/PP-CourseMaterial/blob/master/1.3_Probability_Distributions.md)
- and any other assignments that may be relevant for the model development.

## Member 1 – Time and Events

Focus on:
- `Clock` – keeps track of simulation time. (Preferably using a singleton class practice.)
- `Event` – represents an event.
- `EventType` – identifies the event type. (Using enum class, the purple one.)
- `EventList` – stores scheduled events chronologically.

## Member 2 – Customers and Service Points

Focus on:
- `Customer` – represents each customer.
- `ServicePoint` – represents departments and checkout. It also manages its waiting customers using a queue (e.g. Java's 
Queue interface with LinkedList).
- `ArrivalProcess` – generates arriving customers.

The supermarket has four service points: Produce, Bakery, Deli
and Checkout. All four should use the same `ServicePoint` class
and constructor. Each service point is created as a separate
instance by passing its details to the same constructor.

Checkout should support multiple cashiers, with their number
configurable through an instance variable (field).

## Some practices to consider

- **Interfaces:** Consider using interfaces to define how different classes communicate.
- **Implementation:** A class can implement an interface and provide its actual functionality.

Example:

**EventManager.java** (Interface)

```java
public interface EventManager {
    void addEvent(Event event);
    Event getNextEvent();
    boolean hasEvents();
}
```
**EventList.java** (Model class)
```java
public class EventList implements EventManager {
    // Implementation of methods.
}
```

- Keep classes focused on their own responsibilities.
- Don't forget setters and getters.

## Member 3 – Controller
"yo, that's me :D"

## Member 4 – GUI and Visualization

NOTE: Member 4 can refer to the modules (Jarkko's) and own assignments for:
- [6.4_GUI_design_tools](https://github.com/vesavvo/Object-Oriented-Programming/blob/4bea63a6c089ecb50fd6eb099a35e2cc641f3a37/6.4_GUI_design_tools.md)
- [3.3_2DGraphics_And_Events](https://github.com/jacquesbergelius/PP-CourseMaterial/blob/master/3.3_2DGraphics_And_Events.md)
- and any other assignments that may be relevant for the GUI and visualization development.

**The repository already contains Maven dependencies and the simulator_view.fxml file for SceneBuilder.** 

Focus on:
- Create the JavaFX graphical interface.
- Use **SceneBuilder** to design the interface, so it is easy to make changes later.
- There are two scenes:

### 1. Initial Scene – Before Simulation

Contains the settings for:
- Simulation duration
- Customer arrival rate
- Number of cashiers
- Service time distributions and parameters

**Controls:**
- Start simulation

### 2. Simulation Scene – During Simulation

Contains:
- Create the supermarket visualization on the right, including the layout of service points, queues and cashiers.
- Make the visualization ready for Member 3 to connect customer movement once the Model and Controller are implemented.
- Editable setting slider on the left for customer arrival rate.

**Add space already for these features:**
- Simulation statistics, such as customer counts, queue lengths and waiting times.
  (values for these statistics will be implemented later, only the space is needed for now)

**Controls:**
- Pause / Resume
- Simulation speed
- Reset simulation

**Refer to the following example layout for the supermarket visualization:**

### Example supermarket layout (Mermaid)

```mermaid
flowchart LR
    A[Entrance] --> B[Produce]
    A --> C[Bakery]
    A --> D[Deli]

    B --> E[Checkout Queue]
    C --> E
    D --> E

    E --> F[Cashier 1]
    E --> G[Cashier 2]
    E --> H[Cashier 3]

    F --> I[Exit]
    G --> I
    H --> I
```

