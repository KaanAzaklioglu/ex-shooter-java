Read only after you tried for 10 minutes.

Pseudo-code for reachGoal. Plain steps, no gains: finding good values is your job.

1. Take the goal you were given and squeeze it into the legal range, so it is never below the lowest legal goal or above the highest one.
2. Ask the feedforward for the volts that hold that speed. This is your base push.
3. Read the measured wheel speed from the encoder rate (radians per second).
4. Ask the PID controller for its correction, giving it the measured speed and the goal.
5. Add the correction to the base push.
6. Send that sum to the motor as a voltage.

PID alone would be slow, and a shot that suddenly slows the wheel needs the feedback correction in step 4 to notice it and push harder. Then tune: raise or lower the feedback gain one step at a time and read the tips in the score table. If you ramp the goal a little instead of jumping to it, the motor draws less current at the start.
