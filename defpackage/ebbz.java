package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebbz {
    private Map a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebbz(Map map) {
        this.a = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ecem.c();
        this.a.getClass();
        for (ebbx ebbxVar : ebbx.values()) {
            ebby ebbyVar = (ebby) this.a.get(ebbxVar);
            if (ebbyVar != null) {
                ebbyVar.a();
            }
        }
        this.a = null;
    }
}
