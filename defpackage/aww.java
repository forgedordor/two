package defpackage;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aww {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aww(bly blyVar) {
        this.a = blyVar.d(ImageCaptureFailWithAutoFlashQuirk.class);
        this.b = awv.a(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }
}
