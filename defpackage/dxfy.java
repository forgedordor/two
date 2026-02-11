package defpackage;

import android.os.SystemClock;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxfy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dxfy c(long j) {
        ejwl.a(j >= 0);
        dxfm dxfmVar = new dxfm();
        dxfmVar.a = Long.valueOf(j);
        dxfmVar.b(SystemClock.uptimeMillis());
        return dxfmVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dxfy d() {
        dxfm dxfmVar = new dxfm();
        dxfmVar.a = null;
        dxfmVar.b(SystemClock.uptimeMillis());
        return dxfmVar.a();
    }

    public abstract long a();

    public abstract Long b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return b() == null;
    }
}
