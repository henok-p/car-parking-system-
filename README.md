# Parking Management System

A Java Swing application demonstrating object-oriented programming principles including inheritance, polymorphism, encapsulation, and separation of concerns.

## Architecture Overview

The application follows a layered architecture with clear separation of concerns:

### 1. **Interfaces** (`src/interfaces/`)
- **`ParkingSpot`**: Defines the contract for parking spot behavior
- **`ParkingManager`**: Defines the contract for parking management operations

### 2. **Models** (`src/models/`)
- **`ParkingStatistics`**: Data model for parking statistics
- **`StandardParkingSpot`**: Concrete implementation of ParkingSpot interface
- **`HandicapParkingSpot`**: Specialized parking spot extending StandardParkingSpot

### 3. **Services** (`src/services/`)
- **`ParkingManagementService`**: Business logic implementation of ParkingManager interface

### 4. **UI Components** (`src/ui/`)
- **`ParkingManagementSystemUI`**: Main UI class (Controller)
- **`ParkingSpotButton`**: Custom UI component extending JButton
- **`StatisticsPanel`**: UI component for displaying statistics

### 5. **Enums** (`src/enums/`)
- **`ParkingSpotStatus`**: Enum representing different parking spot states

## Object-Oriented Principles Demonstrated

### 1. **Inheritance**
- `HandicapParkingSpot` extends `StandardParkingSpot`
- `ParkingSpotButton` extends `JButton`
- `StatisticsPanel` extends `JPanel`

### 2. **Polymorphism**
- Different types of parking spots (`StandardParkingSpot`, `HandicapParkingSpot`) can be used interchangeably through the `ParkingSpot` interface
- The UI can handle different parking spot types uniformly
- Service layer can work with any implementation of the `ParkingManager` interface

### 3. **Encapsulation**
- Each class encapsulates its data and provides controlled access through methods
- UI components hide their internal implementation details
- Service layer encapsulates business logic

### 4. **Abstraction**
- Interfaces define contracts without implementation details
- Abstract concepts like "parking spot" and "parking manager" are defined through interfaces

### 5. **Separation of Concerns**
- **UI Layer**: Handles user interface and user interactions
- **Service Layer**: Handles business logic and data management
- **Model Layer**: Represents data structures
- **Interface Layer**: Defines contracts and abstractions

## Design Patterns Used

### 1. **MVC (Model-View-Controller)**
- **Model**: `ParkingManagementService`, `ParkingStatistics`, `ParkingSpot` implementations
- **View**: `ParkingManagementSystemUI`, `StatisticsPanel`, `ParkingSpotButton`
- **Controller**: `ParkingManagementSystemUI` (handles user interactions)

### 2. **Service Layer Pattern**
- `ParkingManagementService` encapsulates business logic
- UI components communicate with the service layer through interfaces

### 3. **Component Pattern**
- Custom UI components (`ParkingSpotButton`, `StatisticsPanel`) encapsulate specific functionality

### 4. **Strategy Pattern** (through interfaces)
- Different parking spot types can be used interchangeably
- Different parking management implementations can be swapped

## Features

### 1. **Multi-floor Parking Management**
- 4 floors with 20 parking spots each
- Visual representation of parking layout
- Real-time statistics updates

### 2. **Different Parking Spot Types**
- **Standard Parking Spots**: Regular parking spots
- **Handicap Parking Spots**: Specialized spots with discount functionality

### 3. **Real-time Statistics**
- Available spots count
- Occupied spots count
- Total spots count
- Occupancy rate calculation

### 4. **Interactive UI**
- Click to select parking spots
- Park/unpark vehicles with license plate validation
- Visual feedback with color-coded spots
- Status messages for user feedback

## How to Run

1. Compile all Java files:
   ```bash
   javac -d bin src/**/*.java src/Main.java
   ```

2. Run the application:
   ```bash
   java -cp bin Main
   ```

## Code Structure

```
src/
├── interfaces/
│   ├── ParkingSpot.java
│   └── ParkingManager.java
├── models/
│   ├── ParkingStatistics.java
│   ├── StandardParkingSpot.java
│   └── HandicapParkingSpot.java
├── services/
│   └── ParkingManagementService.java
├── ui/
│   ├── ParkingManagementSystemUI.java
│   └── components/
│       ├── ParkingSpotButton.java
│       └── StatisticsPanel.java
├── enums/
│   └── ParkingSpotStatus.java
└── Main.java
```

## Benefits of This Architecture

1. **Maintainability**: Clear separation of concerns makes the code easier to maintain
2. **Extensibility**: New parking spot types or management strategies can be easily added
3. **Testability**: Business logic is separated from UI, making it easier to test
4. **Reusability**: Components can be reused in different contexts
5. **Flexibility**: Different implementations can be swapped without changing the UI

## Future Enhancements

1. **Database Integration**: Add persistence layer for parking data
2. **Payment System**: Integrate payment processing for parking fees
3. **Reservation System**: Add ability to reserve parking spots
4. **Reporting**: Add detailed reporting and analytics
5. **Mobile App**: Create mobile interface for the same system 