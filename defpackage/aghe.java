package defpackage;

import android.location.Location;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aghe implements afyw {
    public final Optional a;
    private final fdjx b;
    private final ddnn c;
    private final dnhb d;
    private final crma e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aghe(Optional optional, fdjx fdjxVar, ddnn ddnnVar, dnhb dnhbVar, crma crmaVar) {
        optional.getClass();
        fdjxVar.getClass();
        ddnnVar.getClass();
        crmaVar.getClass();
        this.a = optional;
        this.b = fdjxVar;
        this.c = ddnnVar;
        this.d = dnhbVar;
        this.e = crmaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        aghb aghbVar;
        if (fcxyVar instanceof aghb) {
            aghbVar = (aghb) fcxyVar;
            int i = aghbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aghbVar.c = i - Integer.MIN_VALUE;
            } else {
                aghbVar = new aghb(this, fcxyVar);
            }
        }
        Object objA = aghbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aghbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            defn defnVarC = this.c.c(100);
            final fdap fdapVar = new fdap() { // from class: aggz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    Location location = (Location) obj;
                    if (location != null) {
                        ((cgte) this.a.a.get()).p(location);
                    }
                    return fctx.a;
                }
            };
            defnVarC.a(new defh() { // from class: agha
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defh
                public final void e(Object obj) {
                    fdapVar.invoke(obj);
                }
            });
            aghbVar.c = 1;
            objA = febo.a(defnVarC, aghbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Lafzv;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r8 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r7.invoke(r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.afyw
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aggy aggyVar, fcxy fcxyVar) throws Throwable {
        aghc aghcVar;
        boolean zI;
        if (fcxyVar instanceof aghc) {
            aghcVar = (aghc) fcxyVar;
            int i = aghcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aghcVar.c = i - Integer.MIN_VALUE;
            } else {
                aghcVar = new aghc(this, fcxyVar);
            }
        }
        Object objB = aghcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aghcVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (!this.a.isEmpty()) {
                if (aggyVar.a) {
                    dnhb dnhbVar = this.d;
                    List listB = fcva.b(dngy.b);
                    aghcVar.d = aggyVar;
                    aghcVar.c = 1;
                    objB = dnhbVar.b(listB, aghcVar);
                } else {
                    zI = this.e.i();
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return fctx.a;
        }
        aggyVar = aghcVar.d;
        fctl.b(objB);
        zI = ((Boolean) objB).booleanValue();
        if (zI) {
            auvw.k(this.b, null, null, new aghd(this, null), 3);
            if (aggyVar.a) {
                fdap fdapVar = aggyVar.b;
                aghcVar.d = null;
                aghcVar.c = 2;
            }
        }
        return fctx.a;
    }
}
