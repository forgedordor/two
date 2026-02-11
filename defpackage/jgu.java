package defpackage;

import android.content.ClipData;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jgu {
    private final jgv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jgu(jgv jgvVar) {
        this.a = jgvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a() {
        ClipData primaryClip = this.a.a.getPrimaryClip();
        if (primaryClip != null) {
            return new jlf(primaryClip);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(jlf jlfVar) {
        this.a.a(jlfVar);
        return fctx.a;
    }
}
