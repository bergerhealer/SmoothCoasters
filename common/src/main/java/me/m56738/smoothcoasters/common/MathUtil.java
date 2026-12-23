package me.m56738.smoothcoasters.common;

import net.minecraft.core.Rotations;
import org.joml.Math;
import org.joml.Quaternionfc;
import org.joml.Vector3dc;
import org.joml.Vector3f;

public class MathUtil {
    private MathUtil() {
    }

    public static Rotations getEuler(Quaternionfc quaternion) {
        double x = quaternion.x();
        double y = quaternion.y();
        double z = quaternion.z();
        double w = quaternion.w();

        double rx = 1 - 2 * (y * y + z * z);
        double ry = 2 * (x * y + z * w);
        double rz = 2 * (x * z - y * w);
        double uz = 2 * (y * z + x * w);
        double fz = 1 - 2 * (x * x + y * y);

        if (Math.abs(rz) < 1 - 1e-6) {
            return new Rotations(
                    (float) Math.toDegrees(Math.atan2(uz, fz)),
                    (float) Math.toDegrees(Math.asin(rz)),
                    (float) Math.toDegrees(Math.atan2(-ry, rx))
            );
        } else {
            float sign = rz < 0 ? -1 : 1;
            return new Rotations(
                    0,
                    sign * 90,
                    sign * -2 * (float) Math.toDegrees(Math.atan2(x, w))
            );
        }
    }

    /**
     * Converts a camera rotation into the angles accepted by Camera.setRotation(yaw, pitch, roll),
     * which computes rotationYXZ(PI - yaw, -pitch, -roll).
     *
     * @param dest receives yaw (x), pitch (y) and roll (z) in degrees
     */
    public static Vector3f getCameraAngles(Quaternionfc quaternion, Vector3f dest) {
        double x = quaternion.x();
        double y = quaternion.y();
        double z = quaternion.z();
        double w = quaternion.w();

        // Decompose into Ry(a) * Rx(b) * Rz(c)
        double m12 = 2 * (y * z - x * w);
        double a;
        double b = Math.asin(Math.clamp(-1.0, 1.0, -m12));
        double c;
        if (Math.abs(m12) < 1 - 1e-6) {
            a = Math.atan2(2 * (x * z + y * w), 1 - 2 * (x * x + y * y));
            c = Math.atan2(2 * (x * y + z * w), 1 - 2 * (x * x + z * z));
        } else {
            // Looking straight up/down: yaw and roll rotate around the same axis
            a = Math.atan2(-2 * (x * z - y * w), 1 - 2 * (y * y + z * z));
            c = 0;
        }

        return dest.set(
                (float) (180 - Math.toDegrees(a)),
                (float) -Math.toDegrees(b),
                (float) -Math.toDegrees(c)
        );
    }

    public static float getYaw(Vector3dc forward, Vector3dc up) {
        float yaw;
        if (forward.y() < -0.995) {
            yaw = (float) Math.toDegrees(Math.atan2(-up.x(), up.z()));
        } else if (forward.y() > 0.995) {
            yaw = (float) Math.toDegrees(Math.atan2(up.x(), -up.z()));
        } else {
            yaw = (float) Math.toDegrees(Math.atan2(-forward.x(), forward.z()));
        }
        return yaw;
    }

    public static float getPitch(Vector3dc forward) {
        double forwardXZ = Math.sqrt(forward.x() * forward.x() + forward.z() * forward.z());
        return (float) Math.toDegrees(Math.atan2(-forward.y(), forwardXZ));
    }
}
