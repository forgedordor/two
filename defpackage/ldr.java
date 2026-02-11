package defpackage;

import android.content.Context;
import android.view.PointerIcon;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ldr {
    public final PointerIcon a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ldr(PointerIcon pointerIcon) {
        this.a = pointerIcon;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ldr a(Context context) {
        return new ldr(PointerIcon.getSystemIcon(context, 1002));
    }
}
