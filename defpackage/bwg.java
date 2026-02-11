package defpackage;

import android.os.Trace;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bwg {
    public static final bwg a = new bwg(new bwb());
    public final bwb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private bwg(bwb bwbVar) {
        this.b = bwbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.b.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(azg azgVar) {
        boolean z;
        plm.a("CX:hasCamera");
        try {
            azp azpVar = this.b.e;
            azpVar.getClass();
            azgVar.a(azpVar.c.a());
            z = true;
        } catch (IllegalArgumentException unused) {
            z = false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
        Trace.endSection();
        return z;
    }
}
