package me.m56738.smoothcoasters.common;

import org.joml.Quaternionf;
import org.joml.Quaternionfc;

public interface CameraMixinInterface {
    void smoothcoasters$setCameraRotation(Quaternionfc rotation);

    /**
     * Copies the active camera rotation into {@code dest}.
     *
     * @return false if no rotation is active
     */
    boolean smoothcoasters$getCameraRotation(Quaternionf dest);

    void smoothcoasters$resetCameraRotation();
}
