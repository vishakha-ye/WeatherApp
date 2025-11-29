# ☀️ Modern Weather App (Android)

This is a modern Android weather application built using Kotlin. The application allows users to fetch real-time weather data for any city and display it in an engaging, dynamic user interface.

## ✨ Key Features

* **City Search Functionality:** Utilizes an integrated `SearchView` to fetch weather data for any city entered by the user.
* **Real-Time Data Display:** Fetches and displays accurate weather metrics, including current temperature, max/min temperature, humidity, wind speed, pressure (sea level), and sunrise/sunset times, sourced from the OpenWeatherMap API.
* **Dynamic UI:**
    * The background and the **Lottie animations** automatically change based on the current weather condition (e.g., "Clear Sky," "Rain," "Clouds").
* **Date and Time:** Displays the current day name and the full date.

## 🛠️ Tech Stack & Libraries Used

The project is built using the following key technologies and libraries:

| Category | Component | Description |

| **Language** | Kotlin 
| **Networking** | Retrofit | Type-safe HTTP client used for making API requests to OpenWeatherMap. |
| **Data Parsing** | Gson Converter | Used to convert JSON responses from the API into Kotlin data classes. |
| **UI/UX** | Lottie | Library for displaying high-quality, scalable animations that reflect the weather state. |
| **UI Utility** | View Binding | Used for safer and cleaner access to UI components. |

## ⚙️ Setup and Running the Project

Follow these steps to get a local copy of the project up and running on your machine:

### 1. Clone the Repository

```bash
git clone [Your GitHub Repository Link]
cd wetherapp
