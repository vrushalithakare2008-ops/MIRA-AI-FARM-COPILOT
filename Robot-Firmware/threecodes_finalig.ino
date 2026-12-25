#include <WiFi.h>
#include <WebServer.h>
#include <ESP32Servo.h>

const char* ssid = "YOUR_WIFI_NAME";
const char* password = "YOUR_WIFI_PASSWORD";

WebServer server(80);
Servo soilServo;

// Motor pins
#define ENA 25
#define ENB 33
#define IN1 26
#define IN2 27
#define IN3 14
#define IN4 12

const int motorSpeed = 200;

// Soil sensor and servo
const int SOIL_PIN = 34;
const int SOIL_DRY_RAW = 3235;
const int SOIL_WET_RAW = 1515;
const int SERVO_PIN = 13;
const int SERVO_UP_ANGLE = 180;
const int SERVO_DOWN_ANGLE = 0;

// Function declarations
void setupMotors();
void setupSoilSensor();
void registerMovementRoutes();
void registerSoilRoutes();
void stopMotors();
void setSpeed();
void forward();
void backward();
void left();
void right();
void setup() {
  Serial.begin(115200);

  ESP32PWM::allocateTimer(0);
  ESP32PWM::allocateTimer(1);
  ESP32PWM::allocateTimer(2);
  ESP32PWM::allocateTimer(3);

  // Keep motor setup disabled for now, since the servo worked with it disabled.
  // setupMotors();

  setupSoilSensor();

  WiFi.mode(WIFI_AP);
  WiFi.softAP(ssid, password);

  server.on("/", HTTP_GET, []() {
    server.send(200, "text/plain", "MIRA ONLINE");
  });

  registerMovementRoutes();
  registerSoilRoutes();

  server.begin();
  Serial.print("MIRA IP: ");
  Serial.println(WiFi.softAPIP());
}

void loop() {
  server.handleClient();
}