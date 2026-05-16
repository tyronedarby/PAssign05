# Vehicle Rating System Framework

A Java-based application that mimics the foundational framework for a car rating system, similar to industry platforms like J.D. Power or Kelley Blue Book. This project demonstrates core Object-Oriented Programming (OOP) concepts by managing a collection of different vehicle types (Cars and Trucks) and their associated editorial reviews.

## 🚀 Features

- **Polymorphic Data Management:** Uses a single dynamic list (`ArrayList<Vehicle>`) to store and manage multiple vehicle types.
- **Review System:** Implements a `Reviewable` interface to dynamically attach custom editorial text to any compatible vehicle.
- **Dynamic Formatting:** Leverages overridden methods to print clean, specific technical specifications based on whether the vehicle is a standard passenger car or a heavy-duty truck.

## 🏗️ Architecture & OOP Design

The project is built around classic OOP principles to ensure scalability:

- **Interface (`Reviewable`):** Defines the contract for adding text-based reviews.
- **Abstract Class (`Vehicle`):** Implements `Reviewable`. It acts as the base template for all vehicles, capturing common attributes like `make`, `model`, `year`, and managing encapsulated getters/setters.
- **Subclasses (`Car` & `Truck`):** Inherit from `Vehicle` and extend it with type-specific attributes:
  - `Car`: Adds `seatingCapacity`.
  - `Truck`: Adds `maxTowWeight` (formatted dynamically in lbs).

## 💻 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher.

### Running the Program

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/your-username/vehicle-rating-system.git](https://github.com/your-username/vehicle-rating-system.git)
   cd vehicle-rating-system

```

2. **Compile the Java file:**
```bash
javac PAssign05.java


```



```

3. **Run the application:**
   ```bash
   java PAssign05
   

```

## 📊 Sample Output

When executed, the program instantiates several vehicles, assigns reviews, and outputs their structured technical details:

```text
All Vehicles:
2020 Ford Expedition (Car)
Seating Capacity: 8 people
Big, spacious, and handy, the Expedition is a workhorse but falls short of more appealing rivals.

2019 Toyota Camry (Car)
Seating Capacity: 5 people
No review.

2018 Mazda MX5 (Car)
Seating Capacity: 2 people
A more characterful four-cylinder makes one of our favorites even better.

2016 Ford F-150 (Truck)
Max Tow Weight: 10,400.00 lbs
Turns out there is a replacement for displacement.

2020 Dodge Ram 1500 (Truck)
Max Tow Weight: 7,730.00 lbs
When only a pickup truck will do, the Ram 1500 is the one to choose.

```

---

**Author:** Tyrone Darby

**Course:** CSCI 1302

**Created:** March 21, 2026

```


```
