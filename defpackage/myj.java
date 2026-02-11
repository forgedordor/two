package defpackage;

import android.media.AudioTrack;

/* compiled from: PG */
/* loaded from: classes.dex */
final class myj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(AudioTrack audioTrack, mxe mxeVar) {
        audioTrack.setPreferredDevice(mxeVar == null ? null : mxeVar.a);
    }
}
