package com.assist.ff;

/**
 * No-root cannot read Free Fire memory.
 * This class is the extension point.
 * On emulator you can later add screencap + OpenCV color detection.
 * On real device without root the best you get is manual + soft gesture assist.
 */
public class AimEngine {
    public static void tick() {
        AssistService svc = AssistService.getInstance();
        if (svc == null) return;

        // Example: tiny corrective swipe (replace with real target coords)
        // svc.softAim(540, 960, 560, 940, 40);
    }
}