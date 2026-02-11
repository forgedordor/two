package defpackage;

import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class axt {
    public final boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axt() {
        this.a = awv.a(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }
}
