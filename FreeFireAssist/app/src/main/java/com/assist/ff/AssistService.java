package com.assist.ff;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.view.accessibility.AccessibilityEvent;

public class AssistService extends AccessibilityService {
    private static AssistService instance;

    public static AssistService getInstance() {
        return instance;
    }

    @Override
    public void onServiceConnected() {
        instance = this;
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // optional: detect Free Fire window
    }

    @Override
    public void onInterrupt() {}

    // soft aim: inject a small swipe toward target screen position
    public void softAim(float fromX, float fromY, float toX, float toY, long duration) {
        Path path = new Path();
        path.moveTo(fromX, fromY);
        path.lineTo(toX, toY);

        GestureDescription.StrokeDescription stroke =
                new GestureDescription.StrokeDescription(path, 0, duration);

        GestureDescription gesture = new GestureDescription.Builder()
                .addStroke(stroke)
                .build();

        dispatchGesture(gesture, null, null);
    }
}