package com.google.mediapipe.framework;

import android.graphics.Bitmap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class AndroidPacketCreator extends PacketCreator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AndroidPacketCreator(Graph graph) {
        super(graph);
    }

    public native long nativeCreateRgbaImage(long j, Bitmap bitmap);
}
