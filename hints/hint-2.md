Read only after you tried for 10 minutes.

# Hint 2: the approach

The four TODO steps, with the WPILib classes to look up:

1. Feedforward: build a `SimpleMotorFeedforward` from the published constants (kS, kV, kA). It answers "how many volts keep the wheel at this speed if the model were perfect?" For a steady speed that is mostly kV times the speed. This does most of the work.
2. Feedback: build a `PIDController` from kP, kI and kD. A speed loop has no motion profile, because the goal is a speed and not a place. Feedback only fixes what the model gets wrong, so its gains can be small.
3. Legal range: clamp the goal between the minimum and maximum goal constants before you use it.
4. Output: ask the feedforward for the volts at the goal speed, ask the PID controller for its output with the measured speed (`encoder.getRate()`) and the goal, add the two and send the sum with `motor.setVoltage(...)`.

PID alone is slow here: it has to build up an error before it pushes at all. With the feedforward doing the bulk, the wheel is nearly at speed at once and the PID has only a small job. Be careful with an integral term: while the wheel is far from its goal it keeps adding up, and then the wheel runs past the goal.

After this works, tune kP (and a little kI if the speed sits a bit low) and watch the score table.
