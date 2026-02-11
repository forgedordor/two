package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cabe implements caar {
    public static final int a;
    public final Map b;
    public final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcyh f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Object objE = cpyl.C.e();
        objE.getClass();
        a = ((Number) objE).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cabe(Map map, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        this.b = map;
        this.d = fcsuVar;
        this.c = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        byit byitVar = ((byir) obj).c;
        if (byitVar == null) {
            byitVar = byit.a;
        }
        return byitVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [cmfo, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(byiq byiqVar, fcxy fcxyVar) {
        caba cabaVar;
        if (fcxyVar instanceof caba) {
            cabaVar = (caba) fcxyVar;
            int i = cabaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cabaVar.c = i - Integer.MIN_VALUE;
            } else {
                cabaVar = new caba(this, fcxyVar);
            }
        }
        Object obj = cabaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cabaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            aumc aumcVar = (aumc) aumd.a.createBuilder();
            aumcVar.copyOnWrite();
            aumd aumdVar = (aumd) aumcVar.instance;
            aumdVar.c = 1;
            aumdVar.b |= 1;
            evsn evsnVarBuild = aumcVar.build();
            evsnVarBuild.getClass();
            final aumd aumdVar2 = (aumd) evsnVarBuild;
            aurx aurxVar = (aurx) this.d.b();
            final String strName = byiqVar.name();
            eiju eijuVarH = aurxVar.e.get().j(new ejvr() { // from class: auqg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    cqce cqceVar = aurx.a;
                    aumg builder = ((aumq) obj2).toBuilder();
                    String str = strName;
                    str.getClass();
                    builder.copyOnWrite();
                    aumq aumqVar = (aumq) builder.instance;
                    evub evubVar = aumqVar.F;
                    if (!evubVar.b) {
                        aumqVar.F = evubVar.a();
                    }
                    aumqVar.F.put(str, aumdVar2);
                    return builder.build();
                }
            }).h(new ejvr() { // from class: auqh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    cqce cqceVar = aurx.a;
                    return null;
                }
            }, aurxVar.f);
            cabaVar.c = 1;
            if (fdxs.c(eijuVarH, cabaVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        byir byirVar = (byir) obj2;
        byiq byiqVarB = byiq.b(byirVar.d);
        if (byiqVarB == null) {
            byiqVarB = byiq.UNSPECIFIED;
        }
        byiqVarB.getClass();
        byit byitVar = byirVar.c;
        if (byitVar == null) {
            byitVar = byit.a;
        }
        if (byitVar.f <= 0) {
            ((ains) this.e.b()).e("Bugle.Cms.Backfill.MissingFieldTask.Count", byiqVarB.e);
        }
        byit byitVar2 = byirVar.c;
        if (byitVar2 == null) {
            byitVar2 = byit.a;
        }
        int i = byitVar2.d;
        if (i != 1) {
            if (i == 2) {
                return fdin.a(eicg.a(this.f), new cabb(null, byirVar, this), fcxyVar);
            }
            if (i == 3) {
                return fdin.a(eicg.a(this.f), new cabd(null, byirVar, this), fcxyVar);
            }
            if (i != 5) {
                return cbcw.k();
            }
        }
        return fdin.a(eicg.a(this.f), new cabc(null, byirVar, this), fcxyVar);
    }
}
