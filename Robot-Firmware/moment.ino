void setupMotors() {
  pinMode(ENA, OUTPUT);
  pinMode(ENB, OUTPUT);
  pinMode(IN1, OUTPUT);
  pinMode(IN2, OUTPUT);
  pinMode(IN3, OUTPUT);
  pinMode(IN4, OUTPUT);

  stopMotors();
}

void setSpeed() {
  analogWrite(ENA, motorSpeed);
  analogWrite(ENB, motorSpeed);
}

void stopMotors() {
  digitalWrite(IN1, LOW);
  digitalWrite(IN2, LOW);
  digitalWrite(IN3, LOW);
  digitalWrite(IN4, LOW);
  analogWrite(ENA, 0);
  analogWrite(ENB, 0);
}

void forward() {
  setSpeed();
  digitalWrite(IN1, HIGH);
  digitalWrite(IN2, LOW);
  digitalWrite(IN3, LOW);
  digitalWrite(IN4, HIGH);
}

void backward() {
  setSpeed();
  digitalWrite(IN1, LOW);
  digitalWrite(IN2, HIGH);
  digitalWrite(IN3, HIGH);
  digitalWrite(IN4, LOW);
}

void left() {
  setSpeed();
  digitalWrite(IN1, LOW);
  digitalWrite(IN2, HIGH);
  digitalWrite(IN3, LOW);
  digitalWrite(IN4, HIGH);
}

void right() {
  setSpeed();
  digitalWrite(IN1, HIGH);
  digitalWrite(IN2, LOW);
  digitalWrite(IN3, HIGH);
  digitalWrite(IN4, LOW);
}

void registerMovementRoutes() {
  server.on("/forward", HTTP_GET, []() {
    forward();
    server.send(200, "text/plain", "FORWARD");
  });

  server.on("/backward", HTTP_GET, []() {
    backward();
    server.send(200, "text/plain", "BACKWARD");
  });

  server.on("/left", HTTP_GET, []() {
    left();
    server.send(200, "text/plain", "LEFT");
  });

  server.on("/right", HTTP_GET, []() {
    right();
    server.send(200, "text/plain", "RIGHT");
  });

  server.on("/stop", HTTP_GET, []() {
    stopMotors();
    server.send(200, "text/plain", "STOPPED");
  });
}