package org.firstinspires.ftc.teamcode.ProductionCode.Pedro;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class MainPedro extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 9, -90);
    private final Pose point1 = poseFactory.of(55.75, 25.75, -90);
    private final Pose point2 = poseFactory.of(10.75, 112.75, -90);
    private final Pose point2Control1 = poseFactory.of(4.75, 40.75, 0);
    private final Pose point2Control2 = poseFactory.of(31.75, 76.75, 0);

    public Path path1() {
        return Paths.line(start, point1).constant(point1);
    }

    public Path path2() {
        return Paths.curve(point1, point2Control1, point2Control2, point2).constant(point2);
    }
    public Path fullPath() {
        return Paths.path(path1(), path2());
    }

    @Override
    public void runOpMode() {
        follower = Constants.createFollower(hardwareMap);
        follower.setPose(start);
        follower.update();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        if (isStopRequested()) return;
        // Non movement tasks here

        launcher = new Launcher(hardwareMap, "launchMotor#");
        door = new ballDoor(hardwareMap, "piston");

        // Start moving
        follower.follow(fullPath());

        while (opModeIsActive() && follower.isBusy()) {
            follower.update();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());
            telemetry.update();
        }
    }
}
