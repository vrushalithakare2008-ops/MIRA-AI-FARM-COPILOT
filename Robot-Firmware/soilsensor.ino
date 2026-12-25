void setupSoilSensor() {
  pinMode(SOIL_PIN, INPUT);
  analogReadResolution(12);

  soilServo.setPeriodHertz(50);
  soilServo.attach(SERVO_PIN, 500, 2400);

  if (soilServo.attached()) {
    soilServo.write(SERVO_UP_ANGLE);
    Serial.println("Soil servo attached");
  } else {
    Serial.println("ERROR: Soil servo failed to attach");
  }
}

void registerSoilRoutes() {
  server.on("/soil/measure", HTTP_GET, []() {
    // Keep stopMotors() disabled for now, since it affected servo operation.

    if (!soilServo.attached()) {
      server.send(500, "text/plain", "Servo not attached");
      return;
    }

    Serial.println("Moving soil probe down");
    soilServo.write(SERVO_DOWN_ANGLE);
    delay(5000);

    long total = 0;
    for (int i = 0; i < 10; i++) {
      total += analogRead(SOIL_PIN);
      delay(20);
    }

    int soilRaw = total / 10;
    Serial.print("Raw soil reading: ");
    Serial.println(soilRaw);

    int soilPercent = map(
      constrain(soilRaw, SOIL_WET_RAW, SOIL_DRY_RAW),
      SOIL_DRY_RAW, SOIL_WET_RAW,
      0, 100
    );

    Serial.println("Moving soil probe up");
    soilServo.write(SERVO_UP_ANGLE);
    delay(1000);

    server.send(200, "text/plain", String(soilPercent));
  });
}