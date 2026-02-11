package defpackage;

import android.hardware.camera2.CaptureRequest;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ald implements azw {
    public final bli a = bli.a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ale a() {
        return new ale(blo.f(this.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(bjq bjqVar) {
        c(bjqVar, bjp.OPTIONAL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(bjq bjqVar, bjp bjpVar) {
        for (bjo bjoVar : bjqVar.s()) {
            this.a.d(bjoVar, bjpVar, bjqVar.m(bjoVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(CaptureRequest.Key key, Object obj) {
        this.a.c(ale.d(key), obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(CaptureRequest.Key key, Object obj, bjp bjpVar) {
        this.a.d(ale.d(key), bjpVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azw
    public final bli f() {
        throw null;
    }
}
