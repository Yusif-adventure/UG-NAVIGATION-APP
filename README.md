# UG Navigate: Optimal Routing Solution for University of Ghana Campus

## Project Overview
UG Navigate is a Java application designed to help users find the best route from one location to another on the University of Ghana campus. The application considers various factors such as shortest distance and optimal arrival time, taking into account traffic conditions. 

## Project Objectives
1. Develop an algorithm and a Java application to find the best route from location A to location B on the UG campus.
2. Utilize multiple methods to calculate distance and arrival time, ensuring efficiency and accuracy.
3. Implement sorting algorithms to organize routes based on distance and arrival time.
4. Incorporate a searching algorithm to provide multiple route options for users based on selected landmarks.
5. Enhance algorithm performance using techniques like Divide and Conquer, Greedy, and Dynamic Programming.

## Key Features
- **Algorithm Implementation**: Various algorithms including Dijkstra's, Floyd-Warshall, and A* are implemented to determine efficient routes.
- **Distance Calculation**: The application calculates distances using real-world data and algorithms.
- **Sorting and Printing Routes**: Routes are sorted based on distance and arrival times using Quick Sort and Merge Sort.
- **Landmark-based Route Generation**: Users can input landmarks to generate routes that pass through or near them.

## Getting Started
To set up the project, follow these steps:

1. **Clone the Repository**:
   ```
   git clone https://github.com/yourusername/ug-navigate.git
   ```

2. **Navigate to the Project Directory**:
   ```
   cd ug-navigate
   ```

3. **Build the Project**:
   Use Maven to build the project:
   ```
   mvn clean install
   ```

4. **Run the Application**:
   Execute the main application:
   ```
   mvn exec:java -Dexec.mainClass="com.ugnavigate.UGNavigateApp"
   ```

## Usage
Once the application is running, users can input their starting location and destination, as well as any landmarks they wish to include in their route. The application will then provide the optimal routes based on the implemented algorithms.

## Contributing
Contributions are welcome! Please feel free to submit a pull request or open an issue for any suggestions or improvements.

## License
This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.