package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebfn {
    public final ekgp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebfn(Map map) {
        this.a = ekgp.j(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ebfl a() {
        fcsu fcsuVar = (fcsu) this.a.get(ebfm.MSRP_CLIENT);
        fcsuVar.getClass();
        return (ebfl) fcsuVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ebfl b() {
        fcsu fcsuVar = (fcsu) this.a.get(ebfm.MSRP_SERVER);
        fcsuVar.getClass();
        return (ebfl) fcsuVar.b();
    }
}
