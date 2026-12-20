# Shooter (Java)

Shooter CAD: Codeblvd Shooter (self-made), CC BY 4.0 (creativecommons.org/licenses/by/4.0/)

## Goal

Make a simulated shooter wheel spin up to a goal speed and hold it, even right after a ball leaves the wheel and slows it down. You write the control code in `Shooter.reachGoal`; a hidden grader drives it through several situations and gives you a score out of 100. All speeds in your code are in radians per second (rad/s).

## The real game

The replay CAD is a hooded flywheel shooter from FRC 2020 INFINITE RECHARGE. It fires Power Cells (yellow foam balls, 7 in across) at the Power Port. The hexagon behind the shooter is the outer goal, 30 in across, with the 13 in inner goal behind it. On the field the centre of the Port is 98.25 in up; the picture shows it close and low so it fits.

| Named shot | Goal | Rim speed of the 4 in wheel |
| ---------- | ---- | --------------------------- |
| Close shot | about 200 rad/s | about 10 m/s |
| Far shot | about 280 rad/s | about 14 m/s |

The ball squeezes between the wheel and the hood, and that squeeze is the dip in speed your code has to recover from. The grader picks its own goals. The names are only for you.

## What is in this project

| Path | What it is |
| ---- | ---------- |
| `src/main/java/frc/robot/subsystems/Shooter.java` | The class you finish. Four numbered `TODO` markers. `close()` is already done. |
| `src/main/java/frc/robot/Constants.java` | Ports, legal goal range, the published feedforward numbers, and the numbers you tune. |
| `src/main/java/frc/robot/Robot.java` | Scaffolding robot (trigger spins the wheel up). The grader does not use it. |
| `src/test/java/frc/robot/ShooterSmokeTest.java` | Four quick checks you can run any time. |
| `hints/` | Three hints, from a small nudge to a near-solution. |
| `CREDITS.md` | Where the CAD and the code come from. |

There is no physics model in this project. The simulated mechanism lives in the grader, so your code only talks to
motors and sensors, like on a real robot.

## Data sheet

| Item | Value |
| ---- | ----- |
| Motor | one NEO |
| Gearing | 1.5 to 1 |
| Wheel inertia | 0.004 kg m^2 |
| Legal goals | 0 to 300 rad/s |
| Start | 0 rad/s (at rest) |
| Feedforward | kS 0, kG 0, kV 0.0303, kA 0.0123 |
| Loop time | 20 ms |
| Motor | PWM channel 0 |
| Encoder | DIO channels 0 and 1 |

`kV` is the volts that keep the wheel turning at one radian per second, so `kV` times the goal speed is most of the voltage you need. A wheel has no gravity term, so `kG` is zero.

## Units: rad/s in your code, rpm in the messages

The encoder rate, the goal your method receives and the feedforward numbers are all in radians per second. The grader's check messages show rpm instead, because that is how people talk about a shooter wheel. To compare them, one rpm is 2 pi divided by 60 radians per second. Do the conversion in your head when you read a message; never put rpm into your code.

## What is scored

Each item below is worth part of the 100 points. The grader tells you what it measured, never the limits it compares against.

- Reaches each goal speed.
- Spins up quickly.
- Does not overshoot the goal speed.
- Gets back to speed quickly after a shot (a ball leaving the wheel).
- Holds speed without chatter in the motor command.
- Stops when the goal goes to zero.
- Still works when the wheel weight or the battery strength changes.
- Does not draw absurd current.

A score of 85 or more out of 100 is a green. If the wheel never gets near the goal speed, the other checks are not scored, so start by making it spin up to the goal.

## How to run it

1. `./gradlew test` runs the four smoke tests. On the starter exactly one is red and its message names the step to do next. Make that one green first.
2. `./gradlew grade` downloads the grader (once), runs your `Shooter` through the scenarios and prints a score table
   with a short tip for every check that lost points. Run it as often as you like.

The grade also writes two files under `build/codeblvd/`:

- `score.json`: the table in machine-readable form.
- `trace.json`: the recorded run of the practice scenario (wheel speed, goal, wheel angle, voltage, current over time). The Codeblvd viewer plays it back (see "See your run" below).

A line per grade is added to `.codeblvd/history.jsonl` in this project so you can see your own progress. It stays on your computer.

## See your run

1. `./gradlew grade` writes `build/codeblvd/trace.json`.
2. Get the file. On your own computer it is already in the project folder. In a Codespace, open `build/codeblvd`,
   right-click `trace.json` in the Explorer and choose Download. If you do not see Download, open the file, copy all
   its text and use the paste box in step 3.
3. Open the Codeblvd site, open the Shooter page and choose "Watch a run on the real CAD". Then choose the file or
   drop it on the page, or open "Paste the file text" and paste it.
4. The score shown there comes from your file and is not verified. The real score is the one `./gradlew grade` prints
   and `score.json` holds.

## Hints

Try on your own for ten minutes first. Then open `hints/hint-1.md`. Still stuck? `hint-2.md`, then `hint-3.md`.

## A simplified model

This is a simplified simulation. A real robot also needs SysId to measure its feedforward numbers and tuning on the hardware: a ball squeezed between a wheel and a hood, belt slip, battery sag and a motor that heats up all add effects that this exercise leaves out.

## Optional note

Write one line for yourself: what happened to the wheel speed after a shot when you used feedforward alone, with no feedback?
