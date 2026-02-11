package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fbf {
    public final juo a;
    public final jyq b;
    public final boolean c;
    public final int d = 1;
    public final kio e;
    public final kbi f;
    public final List g;
    private jvf h;
    private kji i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ fbf(juo juoVar, jyq jyqVar, boolean z, kio kioVar, kbi kbiVar, List list) {
        this.a = juoVar;
        this.b = jyqVar;
        this.c = z;
        this.e = kioVar;
        this.f = kbiVar;
        this.g = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return fbg.a(b().a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jvf b() {
        jvf jvfVar = this.h;
        if (jvfVar != null) {
            return jvfVar;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(kji kjiVar) {
        jvf jvfVar = this.h;
        if (jvfVar == null || kjiVar != this.i || jvfVar.c()) {
            this.i = kjiVar;
            jvfVar = new jvf(this.a, jyr.b(this.b, kjiVar), this.g, this.e, this.f);
        }
        this.h = jvfVar;
    }
}
