package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("front_left");
        c.frontRightName.set("front_right");
        c.backLeftName.set("back_left");
        c.backRightName.set("back_right");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(3.871568995197927);
        c.yPodOffset.set(-7.589010403850886);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.2295608648023173);
                Controller secondaryTranslationalForward = Controller.proportional(0.08481660556517763);
                Controller primaryTranslationalLateral = Controller.proportional(0.29832295323157115);
                Controller secondaryTranslationalLateral = Controller.proportional(0.110222359882945);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01691934928872324));
                c.brake.set(Controller.proportionalFeedforward(0.014381446895414754));

                c.headingFeedback.set(Controller.proportional(4.364139686494957));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.03947192576937516, 0.006955700737991252));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08958174854430152, 0.06296312744027653));
                c.quadraticBrakeCoefficients.set(Matrix.diag(6.456221421996403E-4, 0.0011593834547087146));

                c.maxAchievableForwardVelocity.set(62.6903513764365);
                c.maxAchievableStrafeVelocity.set(50.77405355618714);
                c.naturalForwardDeceleration.set(28.556984368799334);
                c.naturalStrafeDeceleration.set(58.665339042076134);
            }
    );
}