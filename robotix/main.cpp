#include <Arduino.h>   // PlatformIO'da bu satır şart

void setup() {
  pinMode(2, OUTPUT);     // GPIO 2'yi çıkış yap
}

void loop() {
  digitalWrite(2, HIGH);  // LED yansın
  delay(1000);            // 1 saniye bekle
  digitalWrite(2, LOW);   // LED sönsün
  delay(1000);            // 1 saniye bekle
}