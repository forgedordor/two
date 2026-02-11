package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ddxf implements ddum {
    private final Status a;
    private final ddxp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddxf(Status status, ddxp ddxpVar) {
        this.a = status;
        this.b = ddxpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfx
    public final Status a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfu
    public final void b() {
        ddxp ddxpVar = this.b;
        if (ddxpVar != null) {
            ddxpVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddum
    public final ddxp c() {
        return this.b;
    }
}
