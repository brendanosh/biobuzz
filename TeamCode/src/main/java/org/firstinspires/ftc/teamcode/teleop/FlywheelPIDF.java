
package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp(name="FlywheelPIDF", group="Linear OpMode")
public class FlywheelPIDF extends OpMode {


    public DcMotorEx shooter;

    public double highVelo = 1500;
    public double lowVelo = 900;

    public double curTargetVelocity = highVelo;

    // PIDF VARIABLES
    double F = 0;
    double P = 0;

    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};

    int stepIndex = 1;



    @Override
    public void init(){
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        telemetry.addLine("Init ocmpdsaoihfj complete");
    }

    @Override
    public void loop() {
        if(gamepad1.yWasPressed()){
            if(curTargetVelocity == highVelo){
                curTargetVelocity = lowVelo;
            }else{
                curTargetVelocity = highVelo;
            }
        }

        if(gamepad1.bWasPressed()){
            stepIndex = (stepIndex+1) % stepSizes.length;
        }

        if(gamepad1.dpadLeftWasPressed()){
            F-=stepSizes[stepIndex];
        }
        if(gamepad1.dpadRightWasPressed()){
            F+=stepSizes[stepIndex];
        }
        if(gamepad1.dpadUpWasPressed()){
            P+=stepSizes[stepIndex];
        }
        if(gamepad1.dpadDownWasPressed()){
            P-=stepSizes[stepIndex];
        }

        // set new coeffs

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,0,0,F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        //set velo
        shooter.setVelocity(curTargetVelocity);
        double curVelocity = shooter.getVelocity();
        double error = curTargetVelocity - curVelocity;

        telemetry.addData("Target Velocity", curTargetVelocity);
        telemetry.addData("Current Velocity", curVelocity);
        telemetry.addData("Error", error);
        telemetry.addLine("-------------------");
        telemetry.addData("P", "%.4f (D-Pad U/D)", P);
        telemetry.addData("P", "%.4f (D-Pad L/R)", F);
        telemetry.addData("Step Size", stepSizes[stepIndex]);
    }
}
