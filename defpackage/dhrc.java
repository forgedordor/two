package defpackage;

import com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhrc implements dhpv {
    private final dhri a;
    private final dhpl b;
    private final diep c;
    private final dhxa d;
    private final fddf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhrc(dhri dhriVar, dhpl dhplVar, diep diepVar, dhxa dhxaVar) {
        diepVar.getClass();
        dhxaVar.getClass();
        fdde fddeVar = fddf.a;
        fddeVar.getClass();
        this.a = dhriVar;
        this.b = dhplVar;
        this.c = diepVar;
        this.d = dhxaVar;
        this.e = fddeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final qav h(dhvb dhvbVar, pzs pzsVar, long j) {
        qau qauVar = new qau(PersephoneDownloadWorker.class);
        qauVar.j(pzsVar);
        pzh pzhVar = new pzh();
        pzhVar.a = dhvbVar.d;
        int iA = dhvh.a(dhvbVar.c);
        if (iA == 0) {
            iA = 1;
        }
        pzhVar.c(dhpw.d(iA));
        pzhVar.b = dhvbVar.e;
        qauVar.g(pzhVar.a());
        qauVar.h(j, TimeUnit.MILLISECONDS);
        qauVar.e(TimeUnit.DAYS);
        return (qav) qauVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (r1.a(r8, r3, r4, true, r6) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqy dhqyVar;
        if (fcxyVar instanceof dhqy) {
            dhqyVar = (dhqy) fcxyVar;
            int i = dhqyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqyVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqyVar = new dhqy(this, fcxyVar);
            }
        }
        dhqy dhqyVar2 = dhqyVar;
        Object obj = dhqyVar2.a;
        Object obj2 = fcyl.a;
        int i2 = dhqyVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhqyVar2.d = dhnvVar;
            dhqyVar2.c = 1;
            if (f(dhnvVar, dhqyVar2) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        dhnvVar = dhqyVar2.d;
        fctl.b(obj);
        dhvj dhvjVarB = this.b.b(dhnvVar.b);
        dhri dhriVar = this.a;
        pzs pzsVarA = dhpw.a(dhnvVar);
        String strC = dhpw.c("moirai_persephone_sync", dhnvVar);
        dhvb dhvbVar = dhvjVarB.c;
        if (dhvbVar == null) {
            dhvbVar = dhvb.a;
        }
        dhvbVar.getClass();
        qav qavVarH = h(dhvbVar, pzsVarA, 0L);
        pzz pzzVar = pzz.a;
        dhqyVar2.d = null;
        dhqyVar2.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object b(dhnv dhnvVar, fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object c(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        Object objG = g(dhnvVar, fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object d(dhnv dhnvVar, fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (g(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhrb dhrbVar;
        if (fcxyVar instanceof dhrb) {
            dhrbVar = (dhrb) fcxyVar;
            int i = dhrbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhrbVar.c = i - Integer.MIN_VALUE;
            } else {
                dhrbVar = new dhrb(this, fcxyVar);
            }
        }
        Object obj = dhrbVar.a;
        Object obj2 = fcyl.a;
        int i2 = dhrbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhrbVar.d = dhnvVar;
            dhrbVar.c = 1;
            if (f(dhnvVar, dhrbVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        dhnvVar = dhrbVar.d;
        fctl.b(obj);
        dhrbVar.d = null;
        dhrbVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r8.b(r7) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqz dhqzVar;
        if (fcxyVar instanceof dhqz) {
            dhqzVar = (dhqz) fcxyVar;
            int i = dhqzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqzVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqzVar = new dhqz(this, fcxyVar);
            }
        }
        Object obj = dhqzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqzVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhri dhriVar = this.a;
            dhqzVar.d = dhnvVar;
            dhqzVar.c = 1;
            if (dhriVar.b("moirai_persephone_scheduled_sync") != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        dhnvVar = dhqzVar.d;
        fctl.b(obj);
        dhri dhriVar2 = this.a;
        String strC = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
        dhqzVar.d = null;
        dhqzVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d0, code lost:
    
        if (r1.a(r12, r3, r4, false, r6) != r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhra dhraVar;
        pzs pzsVarA;
        dhvn dhvnVar;
        long jB;
        Object objB;
        dhvb dhvbVar;
        if (fcxyVar instanceof dhra) {
            dhraVar = (dhra) fcxyVar;
            int i = dhraVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhraVar.d = i - Integer.MIN_VALUE;
            } else {
                dhraVar = new dhra(this, fcxyVar);
            }
        }
        dhra dhraVar2 = dhraVar;
        Object obj = dhraVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dhraVar2.d;
        if (i2 == 0) {
            fctl.b(obj);
            evtg evtgVar = this.b.b(dhnvVar.b).d;
            evtgVar.getClass();
            pzsVarA = dhpw.a(dhnvVar);
            dhvnVar = (dhvn) fcva.Q(evtgVar, 0);
            if (dhvnVar != null) {
                evrj evrjVar = dhvnVar.c;
                if (evrjVar == null) {
                    evrjVar = evrj.a;
                }
                dhxa dhxaVar = this.d;
                jB = evwy.b(evrjVar);
                dhwz dhwzVarA = dhxaVar.a(dhnvVar);
                dhraVar2.e = dhnvVar;
                dhraVar2.f = pzsVarA;
                dhraVar2.g = dhvnVar;
                dhraVar2.a = jB;
                dhraVar2.d = 1;
                objB = dhwzVarA.b(dhraVar2);
                if (objB != fcylVar) {
                    objB.getClass();
                    long jMax = Math.max(0L, jB - (this.c.f().toEpochMilli() - ((Number) objB).longValue()));
                    if (jMax > 0) {
                    }
                    pzs pzsVar = pzsVarA;
                    dhri dhriVar = this.a;
                    String strC = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
                    dhvbVar = dhvnVar.d;
                    if (dhvbVar == null) {
                    }
                    dhvbVar.getClass();
                    qav qavVarH = h(dhvbVar, pzsVar, jHw);
                    pzz pzzVar = pzz.d;
                    dhraVar2.e = null;
                    dhraVar2.f = null;
                    dhraVar2.g = null;
                    dhraVar2.d = 2;
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        long j = dhraVar2.a;
        dhvn dhvnVar2 = dhraVar2.g;
        pzsVarA = dhraVar2.f;
        dhnv dhnvVar2 = dhraVar2.e;
        fctl.b(obj);
        jB = j;
        objB = obj;
        dhvnVar = dhvnVar2;
        dhnvVar = dhnvVar2;
        objB.getClass();
        long jMax2 = Math.max(0L, jB - (this.c.f().toEpochMilli() - ((Number) objB).longValue()));
        long jHw = jMax2 > 0 ? this.e.hw(dhpw.a) + jMax2 : 0L;
        pzs pzsVar2 = pzsVarA;
        dhri dhriVar2 = this.a;
        String strC2 = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
        dhvbVar = dhvnVar.d;
        if (dhvbVar == null) {
            dhvbVar = dhvb.a;
        }
        dhvbVar.getClass();
        qav qavVarH2 = h(dhvbVar, pzsVar2, jHw);
        pzz pzzVar2 = pzz.d;
        dhraVar2.e = null;
        dhraVar2.f = null;
        dhraVar2.g = null;
        dhraVar2.d = 2;
    }
}
