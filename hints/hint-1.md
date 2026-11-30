Read only after you tried for 10 minutes.

# Hint 1: a nudge

Picture the wheel already spinning at the goal speed. What does the motor have to keep doing to stop friction and the motor's own back-voltage from slowing it down? If your command were zero whenever the error is zero, what would happen to the wheel?

Now a ball leaves the wheel and takes some speed with it. Your code did not ask for that. What tells your code the wheel got slower? Could a number you compute from the goal alone ever notice it?

Last check: the encoder rate, the goal and the feedforward constants must speak the same unit. Which unit does `kV` use for speed, and which unit does `encoder.getRate()` report once the distance per pulse is set in radians?
