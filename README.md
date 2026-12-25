# MIRA-AI-FARM-COPILOT
AI-powered agriculture robot and mobile application.
# 🌱 MIRA – AI Farm Copilot

**Bringing Artificial Intelligence and Robotics into Agriculture.**

MIRA is a project built with one simple idea: *How can we use technology to make farming smarter and easier?*

It combines an agricultural robot, an Android application, IoT sensors, and AI to create a platform that can assist farmers with everyday agricultural tasks.

The goal is to bring different technologies together in one place rather than making farmers depend on separate tools for every task.

## 💡 What is MIRA?

MIRA (AI Farm Copilot) is an AI-powered agricultural assistance platform.

It consists of a mobile application that communicates with an ESP32-based robot and provides access to AI-powered agricultural assistance.

We are developing MIRA step by step, testing different features and bringing them together into one integrated system.

## ✨ What can MIRA do?

### 🌿 AI Plant Analysis
- Analyzes plant images using AI.
- Helps identify possible plant diseases.
- Provides useful information and agricultural suggestions.
- Includes a working demonstration of AI-based plant analysis.

### 🤖 Robot Control
- Controls the robot wirelessly through Wi-Fi.
- Supports forward, backward, left, and right movement.
- Includes stop and emergency stop controls.
- Uses an ESP32 and motor driver for robot movement.

### 🌱 Sensor Integration
- Soil moisture monitoring.
- Environmental data collection.
- Integration of sensors for agricultural applications.

### 🧠 AI Farm Assistant
- Provides AI-powered agricultural assistance.
- Helps users explore crop-related information.
- Designed to make agricultural information easier to access.

### 📱 Android Application
The mobile application acts as the main interface for MIRA.

It is developed using Kotlin and Jetpack Compose and includes sections for:
- Home
- Farm
- Robot control
- AI assistant
- Finance

## 🔧 Technologies We Use

| Area | Technology |
|---|---|
| Android App | Kotlin, Jetpack Compose |
| AI | Google Gemini API |
| Backend | Firebase |
| Microcontroller | ESP32 |
| Firmware | Arduino C++ |
| Motor Driver | L298N |
| Development Tools | Android Studio, Arduino IDE |

## 🔩 Hardware

Some of the main hardware components used in the project are:

- ESP32 development board
- L298N motor driver
- DC geared motors
- Robot chassis and wheels
- Agricultural sensors
- Camera module for vision-based applications

## 📂 Project Structure

```text
MIRA-AI-FARM-COPILOT/
│
├── Robot-Firmware/
│   ├── moment.ino
│   ├── soilsensor.ino
│   ├── threecodes_finalig.ino
│   └── README.md
│
├── MainActivity.kt
│
└── README.md
```

## 🚧 Current Development

MIRA is currently under development.

We have worked on the Android application, ESP32-based robot movement, wireless communication, and an AI plant-analysis demonstration.

We are also working on sensor integration and connecting the different parts into a more complete system.

## 🔭 What's Next?

There is still a lot we want to achieve with MIRA:

- Improve autonomous robot navigation.
- Expand sensor-based monitoring.
- Improve AI-based plant analysis.
- Develop better farm monitoring features.
- Bring more robot functions into the mobile application.

## 🌍 Our Vision

We believe technology should solve real-world problems, not just look impressive in a demonstration.

With MIRA, we want to explore how affordable robotics, IoT, and AI can work together to support farmers and make smart farming more accessible.

**MIRA is a work in progress, and this is just the beginning.** 🌱

## 📱 Application Screenshots

### Home Dashboard
![Home Light](images/home-light.png)
![Home Dark](images/home-dark.png.jpeg)

### Farm Dashboard
![Farm Dashboard](images/farm-dashboard.png.jpg)
![Farm Health](images/farm-health.png.jpg)
![Sensor History](images/sensor-history.png.jpg)

### Robot Control
![Robot Control](images/robot-control.png.jpg)
![Autonomous Mode](images/autonomous-mode.png.jpg)

### AI Assistant
![AI Assistant](images/ai-assistant.png.jpg)

### Farm Finance
![Farm Finance](images/farm-finance.png.jpg)
![Transaction History](images/transaction-history.png.jpg)

### App Menu
![App Menu](images/app-menu.png.jpg)

---

**Project Maintainer:** Vrushali Thakare

*Built with curiosity, experimentation, and a vision for smarter agriculture.*
