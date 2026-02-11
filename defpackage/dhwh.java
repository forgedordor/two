package defpackage;

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhwh implements dhwf {
    private final dhwf a;
    private final dhwf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhwh(dhwf dhwfVar, dhwf dhwfVar2) {
        this.a = dhwfVar;
        this.b = dhwfVar2;
        new ConcurrentHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dhwf c(dhvz dhvzVar) {
        if (!(dhvzVar instanceof dhvy) || ((dhvy) dhvzVar).f == null) {
            return this.a;
        }
        dhwf dhwfVar = this.b;
        if (dhwfVar != null) {
            return dhwfVar;
        }
        throw new IllegalStateException("VM unavailable for loading protections");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhob
    public final Object a(fcxy fcxyVar) {
        return this.a.a(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwf
    public final Object b(dhvz dhvzVar, fcxy fcxyVar) {
        return c(dhvzVar).b(dhvzVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhro
    public final Object d(dhvy dhvyVar, fcxy fcxyVar) {
        return c(dhvyVar).d(dhvyVar, fcxyVar);
    }
}
