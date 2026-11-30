// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.Shooter;
import org.wpilib.driverstation.Joystick;
import org.wpilib.framework.TimedRobot;

/**
 * Scaffolding robot: hold the trigger to spin the wheel up to the setpoint, release it to let it stop. The
 * grader does not use this class; it drives your Shooter class directly.
 */
public class Robot extends TimedRobot {
  private final Joystick joystick = new Joystick(Constants.JOYSTICK_PORT);
  private final Shooter shooter = new Shooter();

  public Robot() {}

  @Override
  public void teleopPeriodic() {
    if (joystick.getTrigger()) {
      shooter.reachGoal(Constants.SETPOINT);
    } else {
      shooter.reachGoal(0.0);
    }
  }

  @Override
  public void disabledInit() {
    shooter.stop();
  }

  @Override
  public void close() {
    shooter.close();
    super.close();
  }
}
