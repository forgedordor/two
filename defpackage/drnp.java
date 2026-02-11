package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drnp extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drnp() {
        super(drnr.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Map map) {
        copyOnWrite();
        drnr drnrVar = (drnr) this.instance;
        drnr drnrVar2 = drnr.a;
        evub evubVar = drnrVar.d;
        if (!evubVar.b) {
            drnrVar.d = evubVar.a();
        }
        drnrVar.d.putAll(map);
    }
}
