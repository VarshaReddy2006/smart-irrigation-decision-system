# Smart Irrigation Decision System

A small Java program that translates soil moisture, temperature, humidity and rain probability into a recommendation. It separates decision rules from console input and validates environmental ranges.

## Run
Install a JDK and run `javac Main.java` followed by `java Main`. Run `java Main --test` for six validation and recommendation checks.

The thresholds are illustrative, not calibrated to a crop or soil type. The system recommends waiting when rain is likely or soil moisture is adequate; no actual water savings have been measured.
