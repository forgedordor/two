package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajdy {
    public final ecjh a;
    public final fdjx b;
    public final eizx c;
    public final ajcd d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajdy(ecjh ecjhVar, fcsu fcsuVar, fdjx fdjxVar, eizx eizxVar, ajcd ajcdVar) {
        ecjhVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        eizxVar.getClass();
        this.a = ecjhVar;
        this.e = fcsuVar;
        this.b = fdjxVar;
        this.c = eizxVar;
        this.d = ajcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ajda ajdaVar;
        if (fcxyVar instanceof ajda) {
            ajdaVar = (ajda) fcxyVar;
            int i = ajdaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajdaVar.c = i - Integer.MIN_VALUE;
            } else {
                ajdaVar = new ajda(this, fcxyVar);
            }
        }
        Object objA = ajdaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajdaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ajbu ajbuVar = (ajbu) ((Optional) this.e.b()).get();
            ajdaVar.c = 1;
            objA = ajbuVar.a(ajdaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        efwo efwoVar = (efwo) objA;
        if (efwoVar != null) {
            return new Integer(efwoVar.a());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        ajdb ajdbVar;
        if (fcxyVar instanceof ajdb) {
            ajdbVar = (ajdb) fcxyVar;
            int i = ajdbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajdbVar.c = i - Integer.MIN_VALUE;
            } else {
                ajdbVar = new ajdb(this, fcxyVar);
            }
        }
        Object objA = ajdbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajdbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.b.hE();
            ajdc ajdcVar = new ajdc(this, null);
            ajdbVar.c = 1;
            objA = eicj.a(fcyhVarHE, ajdcVar, ajdbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(fcxy fcxyVar) {
        return eicj.a(this.b.hE(), new ajdd(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(final int i, final boolean z, fcxy fcxyVar) {
        final int iA = this.d.a();
        Object objB = crrj.b(this.a, new fdap() { // from class: ajcv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ajcq ajcqVar = (ajcq) obj;
                Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((ajct) ajcqVar.instance).c));
                int i2 = i;
                ajcn ajcnVar = (ajcn) Map.EL.getOrDefault(mapUnmodifiableMap, Integer.valueOf(i2), ajcn.a);
                java.util.Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(ajcnVar.c);
                int i3 = iA;
                ajcp ajcpVar = (ajcp) Map.EL.getOrDefault(mapUnmodifiableMap2, Integer.valueOf(i3), ajcp.a);
                int i4 = ajcpVar.b & 4;
                boolean z2 = z;
                if (i4 != 0) {
                    if (ajcpVar.e || !z2) {
                        return fctx.a;
                    }
                    z2 = true;
                }
                ajcl ajclVar = (ajcl) ajcnVar.toBuilder();
                ajco ajcoVar = (ajco) ajcpVar.toBuilder();
                ajcoVar.copyOnWrite();
                ajcp ajcpVar2 = (ajcp) ajcoVar.instance;
                ajcpVar2.b |= 4;
                ajcpVar2.e = z2;
                ajclVar.a(i3, (ajcp) ajcoVar.build());
                ajcqVar.a(i2, (ajcn) ajclVar.build());
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i, int i2) {
        ejaa.a(fdjy.b(eicg.a(this.b.hE())), this.c, new ajcw(null, this, i2, i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Instant instant) {
        instant.getClass();
        int iB = ajcd.b(instant);
        ejaa.a(fdjy.b(eicg.a(this.b.hE())), this.c, new ajdk(null, this, iB));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Instant instant) {
        instant.getClass();
        int iB = ajcd.b(instant);
        ejaa.a(fdjy.b(eicg.a(this.b.hE())), this.c, new ajdm(null, this, iB));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Instant instant) {
        instant.getClass();
        int iB = ajcd.b(instant);
        ejaa.a(fdjy.b(eicg.a(this.b.hE())), this.c, new ajdo(null, this, iB));
    }
}
