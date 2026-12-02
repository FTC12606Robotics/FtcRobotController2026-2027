package org.firstinspires.ftc.teamcode.ProductionCode.Pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    // 1. Replace this block with what AutoTune generates after Mecanum Procedure
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("rightBackDrive");
        c.frontRightName.set("leftBackDrive");
        c.backLeftName.set("rightFrontDrive");
        c.backRightName.set("leftFrontDrive");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // 2. Replace this block with what AutoTune generates after Pinpoint Procedure
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-3.6781434186800257);
        c.yPodOffset.set(-4.2063399187223185);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    // 3. Replace this block with what AutoTune generates after Foresight Procedure
    public static ForesightConfig followerConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.18060962543227968);
                Controller secondaryTranslationalForward = Controller.proportional(0.06673043061915448);
                Controller primaryTranslationalLateral = Controller.proportional(0.256577725356814);
                Controller secondaryTranslationalLateral = Controller.proportional(0.09479861363625462);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017731842609758068));
                c.brake.set(Controller.proportionalFeedforward(0.015072066218294357));

                c.headingFeedback.set(Controller.proportional(3.2499180969187305));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.039901425572909294, 0.005806157651853313));

                c.linearBrakeCoefficients.set(Matrix.diag(-0.027992141723756525, 0.06021246473393768));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.003999069438456764, -3.937193769902728E-4));

                c.maxAchievableForwardVelocity.set(59.00382363072903);
                c.maxAchievableStrafeVelocity.set(49.86135776255662);
                c.naturalForwardDeceleration.set(35.60409501032388);
                c.naturalStrafeDeceleration.set(60.34265620432657);
            }
    );

    // Used by your Autonomous OpModes to create the Follower
    public static Follower createFollower(HardwareMap hardwareMap) {
        return new Follower(
                new PinpointLocalizer(hardwareMap, localizerConfig),
                new Mecanum(hardwareMap, drivetrainConfig),
                new Foresight(followerConfig)
        );
    }
}
