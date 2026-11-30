// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * Ports, limits and the numbers you tune. The physical shooter (gearing, wheel weight, motor) is simulated by
 * the grader, not by this project; its data sheet is in README.md. Every speed in this project is in radians
 * per second (rad/s), never rpm. Check messages from the grader show rpm so they are easy to picture.
 */
public class Constants {
  public static final int MOTOR_PORT = 0;
  public static final int ENCODER_A_CHANNEL = 0;
  public static final int ENCODER_B_CHANNEL = 1;
  public static final int JOYSTICK_PORT = 0;

  /** Lowest legal goal speed, in rad/s. The wheel only spins one way. */
  public static final double MIN_GOAL = 0.0;
  /** Highest legal goal speed, in rad/s. Goals above this are not asked for. */
  public static final double MAX_GOAL = 300.0;

  // Published feedforward numbers (they match the data sheet in README.md).
  public static final double SHOOTER_KS = 0.0; // volts (V)
  public static final double SHOOTER_KG = 0.0; // volts (V); a wheel has no gravity term, so this stays zero
  public static final double SHOOTER_KV = 0.0303; // volts per radian per second (V/(rad/s))
  public static final double SHOOTER_KA = 0.0123; // volts per radian per second squared (V/(rad/s^2))

  // Numbers you are expected to tune.
  public static final double SHOOTER_KP = 0.02; // volts per rad/s of speed error: how hard feedback pushes
  public static final double SHOOTER_KI = 0.0; // volts per rad of accumulated speed error
  public static final double SHOOTER_KD = 0.0; // usually stays zero for a wheel speed loop

  /** Goal used by the scaffolding Robot class when the trigger is held, in rad/s. */
  public static final double SETPOINT = 200.0;

  // distance per pulse = (angle per revolution) / (pulses per revolution) = (2 * Pi) / ppr
  // The encoder sits on the wheel shaft, so with this value encoder.getRate() is in radians per second.
  public static final double SHOOTER_ENCODER_RAD_PER_PULSE = 2.0 * Math.PI / 4096;
}
