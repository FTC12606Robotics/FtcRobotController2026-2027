package org.firstinspires.ftc.teamcode.ProductionCode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Launcher {

    public DcMotorEx flywheelMotor;
    public String motorName;
    public double highVelocity = 3000;
    public double lowVelocity = 2000;

    double curTargetVelocity = highVelocity;

    double F = 0;
    double P = 0;

    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};

    int stepIndex = 1;

    public Launcher(HardwareMap hardwareMap, String motorName) {
        this.motorName = motorName;
        try {
            flywheelMotor = hardwareMap.get(DcMotorEx.class, motorName);
            flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);

            PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
            flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        } catch (Exception e) {
            flywheelMotor = null;
        }
    }

    public void update(Gamepad gamepad, Telemetry telemetry) {
        if (flywheelMotor == null) {
            if (telemetry != null && motorName != null) {
                telemetry.addData(motorName, "NOT FOUND in robot config!");
            }
            return;
        }

        if (gamepad == null) {
            return;
        }

        if (gamepad.yWasPressed()) {
            if (curTargetVelocity == highVelocity) {
                curTargetVelocity = lowVelocity;
            } else {
                curTargetVelocity = highVelocity;
            }
        }



        // set new PIDF coefficients
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        // set velocity
        flywheelMotor.setVelocity(curTargetVelocity);

        double curVelocity = flywheelMotor.getVelocity();
        double error = curTargetVelocity - curVelocity;

        if (telemetry != null) {
            telemetry.addData("Target Velocity", curTargetVelocity);
            telemetry.addData("Current Velocity", "%.2f", curVelocity);
            telemetry.addData("Error", "%.2f", error);
            telemetry.addLine("---------------------------");
            telemetry.addData("Tuning P", "%.4f (D-Pad U/D)", P);
            telemetry.addData("Tuning F", "%.4f (D-Pad L/R)", F);
            telemetry.addData("Step Size", "%.4f (B Button)", stepSizes[stepIndex]);
        }
    }

    /**
     * Overload for dual-gamepad control: checks gamepad2 (Operator) first, falls back to gamepad1 (Driver).
     */
    public void update(Gamepad gamepad1, Gamepad gamepad2, Telemetry telemetry) {
        if (gamepad2 != null && (gamepad2.yWasPressed() || gamepad2.bWasPressed() || gamepad2.dpadLeftWasPressed() || gamepad2.dpadRightWasPressed() || gamepad2.dpadUpWasPressed() || gamepad2.dpadDownWasPressed())) {
            update(gamepad2, telemetry);
        } else {
            update(gamepad1, telemetry);
        }
    }
}