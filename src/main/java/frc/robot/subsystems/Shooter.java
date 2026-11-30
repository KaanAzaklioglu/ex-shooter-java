// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.Encoder;

/**
 * Shooter subsystem. Your job: fill in the four TODO markers below so the wheel reaches a goal speed and
 * holds it, even right after a ball leaves it. Speeds are in radians per second (rad/s), the same unit
 * the encoder rate and the feedforward numbers use. Run {@code ./gradlew test} for a quick check and
 * {@code ./gradlew grade} for a score.
 */
public class Shooter implements AutoCloseable {
  // TODO(1) Build a SimpleMotorFeedforward from the published feedforward constants in Constants
  //         (SHOOTER_KS, SHOOTER_KV, SHOOTER_KA) and keep it in a field here.

  // TODO(2) Build a PIDController from SHOOTER_KP, SHOOTER_KI and SHOOTER_KD and keep it in a
  //         field here. A speed loop has no motion profile: the goal is a speed, not a place.

  private final Encoder encoder =
      new Encoder(Constants.ENCODER_A_CHANNEL, Constants.ENCODER_B_CHANNEL);
  private final PWMSparkMax motor = new PWMSparkMax(Constants.MOTOR_PORT);

  /** Subsystem constructor. */
  public Shooter() {
    // The encoder reports radians: every pulse is a small part of one turn, so getRate() is rad/s.
    encoder.setDistancePerPulse(Constants.SHOOTER_ENCODER_RAD_PER_PULSE);
  }

  /**
   * Run the control loop for one 20 ms step: bring the wheel to the goal speed and keep it there. The
   * grader calls this every step with the current goal.
   *
   * @param goalRadPerSec the wheel speed to reach, in radians per second (0 is stopped)
   */
  public void reachGoal(double goalRadPerSec) {
    // TODO(3) Keep the goal inside the legal range (Constants.MIN_GOAL to Constants.MAX_GOAL)
    //         before you use it. A clamp does this in one line.

    // TODO(4) Ask the feedforward for the volts that hold the goal speed, ask the PID controller for
    //         its correction from the measured speed (encoder.getRate()) toward the goal, and send the
    //         sum to the motor with motor.setVoltage(...).

    // Placeholder so the project compiles: commands 0 volts until you finish the last step.
    motor.setVoltage(0.0);
  }

  /** Stop the motor output. */
  public void stop() {
    motor.setThrottle(0.0);
  }

  /** Already done for you: frees the motor and encoder so the grader can build a fresh Shooter. */
  @Override
  public void close() {
    encoder.close();
    motor.close();
  }
}
