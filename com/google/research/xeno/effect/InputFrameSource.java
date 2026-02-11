package com.google.research.xeno.effect;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum InputFrameSource {
    BACK_CAMERA(0),
    FRONT_CAMERA_MIRRORED(1),
    FRONT_CAMERA_NONMIRRORED(2),
    VIDEO(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    InputFrameSource(int i) {
        this.e = i;
    }
}
