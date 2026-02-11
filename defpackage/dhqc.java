package defpackage;

import com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker;
import com.google.android.libraries.abuse.hades.moirai.download.PersephoneSchedulerWorker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhqc implements dhpv {
    private final dhri a;
    private final dhpl b;
    private final diep c;
    private final dhxa d;
    private final fddf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhqc(dhri dhriVar, dhpl dhplVar, diep diepVar, dhxa dhxaVar) {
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
    static /* synthetic */ qav g(dhnv dhnvVar, dhvb dhvbVar, pzs pzsVar, boolean z, long j, int i) {
        boolean z2 = z & ((i & 8) == 0);
        qau qauVar = new qau(z2 ? PersephoneDownloadWorker.class : PersephoneSchedulerWorker.class);
        qauVar.j(pzsVar);
        if (!z2) {
            qauVar.d(dhpw.c("moirai_persephone_scheduled_sync", dhnvVar));
        }
        pzh pzhVar = new pzh();
        pzhVar.a = dhvbVar.d;
        int iA = dhvh.a(dhvbVar.c);
        int i2 = iA != 0 ? iA : 1;
        if ((i & 16) != 0) {
            j = 0;
        }
        pzhVar.c(dhpw.d(i2));
        pzhVar.b = dhvbVar.e;
        qauVar.g(pzhVar.a());
        qauVar.h(j, TimeUnit.MILLISECONDS);
        qauVar.e(TimeUnit.DAYS);
        return (qav) qauVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r4.a(r2, r6, r7, true, r9) == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.dhpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhpz dhpzVar;
        dhnv dhnvVar2 = dhnvVar;
        if (fcxyVar instanceof dhpz) {
            dhpzVar = (dhpz) fcxyVar;
            int i = dhpzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhpzVar.c = i - Integer.MIN_VALUE;
            } else {
                dhpzVar = new dhpz(this, fcxyVar);
            }
        }
        dhpz dhpzVar2 = dhpzVar;
        Object obj = dhpzVar2.a;
        Object obj2 = fcyl.a;
        int i2 = dhpzVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhpzVar2.d = dhnvVar2;
            dhpzVar2.c = 1;
            if (f(dhnvVar2, dhpzVar2) != obj2) {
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
        dhnvVar2 = dhpzVar2.d;
        fctl.b(obj);
        dhnv dhnvVar3 = dhnvVar2;
        dhpl dhplVar = this.b;
        pzs pzsVarA = dhpw.a(dhnvVar3);
        dhvj dhvjVarB = dhplVar.b(dhnvVar3.b);
        dhri dhriVar = this.a;
        String strC = dhpw.c("moirai_persephone_sync", dhnvVar3);
        dhvb dhvbVar = dhvjVarB.c;
        if (dhvbVar == null) {
            dhvbVar = dhvb.a;
        }
        dhvb dhvbVar2 = dhvbVar;
        dhvbVar2.getClass();
        qav qavVarG = g(dhnvVar3, dhvbVar2, pzsVarA, true, 0L, 16);
        pzz pzzVar = pzz.a;
        dhpzVar2.d = null;
        dhpzVar2.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object b(dhnv dhnvVar, fcxy fcxyVar) {
        qau qauVar = new qau(PersephoneDownloadWorker.class);
        qauVar.j(dhpw.a(dhnvVar));
        qauVar.e(TimeUnit.DAYS);
        Object objA = this.a.a(dhpw.c("moirai_persephone_sync", dhnvVar), (qav) qauVar.b(), pzz.b, false, fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object c(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        Object objE = e(dhnvVar, fcxyVar);
        return objE == fcyl.a ? objE : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhpv
    public final Object d(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        Object objF = f(dhnvVar, fcxyVar);
        return objF == fcyl.a ? objF : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (f(r1, r3) != r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0129, code lost:
    
        if (((defpackage.dhpq) r2).a.e(r1) == r4) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c3 -> B:17:0x0053). Please report as a decompilation issue!!! */
    @Override // defpackage.dhpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqb dhqbVar;
        dhnv dhnvVar2;
        Iterator it;
        pzs pzsVar;
        ArrayList arrayList;
        dhnv dhnvVar3 = dhnvVar;
        if (fcxyVar instanceof dhqb) {
            dhqbVar = (dhqb) fcxyVar;
            int i = dhqbVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqbVar.g = i - Integer.MIN_VALUE;
            } else {
                dhqbVar = new dhqb(this, fcxyVar);
            }
        }
        Object obj = dhqbVar.e;
        Object obj2 = fcyl.a;
        int i2 = dhqbVar.g;
        if (i2 == 0) {
            fctl.b(obj);
            dhqbVar.h = dhnvVar3;
            dhqbVar.g = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                long j = dhqbVar.d;
                Object obj3 = dhqbVar.c;
                dhvn dhvnVar = dhqbVar.j;
                Object obj4 = dhqbVar.b;
                Object obj5 = dhqbVar.a;
                pzsVar = dhqbVar.i;
                dhnvVar2 = dhqbVar.h;
                fctl.b(obj);
                long jB = j;
                dhvn dhvnVar2 = dhvnVar;
                dhqb dhqbVar2 = dhqbVar;
                Object obj6 = obj;
                ArrayList arrayList2 = obj3;
                arrayList = obj5;
                Iterator it2 = obj4;
                pzs pzsVar2 = pzsVar;
                dhnv dhnvVar4 = dhnvVar2;
                obj6.getClass();
                long jMax = Math.max(0L, jB - (this.c.f().toEpochMilli() - ((Number) obj6).longValue()));
                long jHw = jMax > 0 ? this.e.hw(dhpw.a) + jMax : 0L;
                dhvb dhvbVar = dhvnVar2.d;
                if (dhvbVar == null) {
                    dhvbVar = dhvb.a;
                }
                dhvb dhvbVar2 = dhvbVar;
                dhvbVar2.getClass();
                arrayList2.add(g(dhnvVar4, dhvbVar2, pzsVar2, false, jHw, 8));
                dhqbVar = dhqbVar2;
                dhnvVar2 = dhnvVar4;
                pzsVar = pzsVar2;
                it = it2;
                if (it.hasNext()) {
                    dhvn dhvnVar3 = (dhvn) it.next();
                    evrj evrjVar = dhvnVar3.c;
                    if (evrjVar == null) {
                        evrjVar = evrj.a;
                    }
                    dhxa dhxaVar = this.d;
                    jB = evwy.b(evrjVar);
                    dhwz dhwzVarA = dhxaVar.a(dhnvVar2);
                    dhqbVar.h = dhnvVar2;
                    dhqbVar.i = pzsVar;
                    dhqbVar.a = arrayList;
                    dhqbVar.b = it;
                    dhqbVar.j = dhvnVar3;
                    dhqbVar.c = arrayList;
                    dhqbVar.d = jB;
                    dhqbVar.g = 2;
                    Object objB = dhwzVarA.b(dhqbVar);
                    if (objB != obj2) {
                        dhvnVar2 = dhvnVar3;
                        dhqbVar2 = dhqbVar;
                        obj6 = objB;
                        arrayList2 = arrayList;
                        it2 = it;
                        pzs pzsVar22 = pzsVar;
                        dhnv dhnvVar42 = dhnvVar2;
                        obj6.getClass();
                        long jMax2 = Math.max(0L, jB - (this.c.f().toEpochMilli() - ((Number) obj6).longValue()));
                        long jHw2 = jMax2 > 0 ? this.e.hw(dhpw.a) + jMax2 : 0L;
                        dhvb dhvbVar3 = dhvnVar2.d;
                        if (dhvbVar3 == null) {
                        }
                        dhvb dhvbVar22 = dhvbVar3;
                        dhvbVar22.getClass();
                        arrayList2.add(g(dhnvVar42, dhvbVar22, pzsVar22, false, jHw2, 8));
                        dhqbVar = dhqbVar2;
                        dhnvVar2 = dhnvVar42;
                        pzsVar = pzsVar22;
                        it = it2;
                        if (it.hasNext()) {
                        }
                    }
                } else {
                    dhri dhriVar = this.a;
                    dhqbVar.h = null;
                    dhqbVar.i = null;
                    dhqbVar.a = null;
                    dhqbVar.b = null;
                    dhqbVar.j = null;
                    dhqbVar.c = null;
                    dhqbVar.g = 3;
                }
                return obj2;
            }
            dhnvVar3 = dhqbVar.h;
            fctl.b(obj);
        }
        dhpl dhplVar = this.b;
        pzs pzsVarA = dhpw.a(dhnvVar3);
        evtg evtgVar = dhplVar.b(dhnvVar3.b).d;
        evtgVar.getClass();
        ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar, 10));
        dhnvVar2 = dhnvVar3;
        it = evtgVar.iterator();
        pzsVar = pzsVarA;
        arrayList = arrayList3;
        if (it.hasNext()) {
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (((defpackage.dhpq) r9).a.a(r8) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqa dhqaVar;
        if (fcxyVar instanceof dhqa) {
            dhqaVar = (dhqa) fcxyVar;
            int i = dhqaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqaVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqaVar = new dhqa(this, fcxyVar);
            }
        }
        Object obj = dhqaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dhri dhriVar = this.a;
            dhqaVar.d = dhnvVar;
            dhqaVar.c = 1;
            if (dhriVar.b("moirai_persephone_scheduled_sync") != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            dhnvVar = dhqaVar.d;
            fctl.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            dhnvVar = dhqaVar.d;
            fctl.b(obj);
            dhri dhriVar2 = this.a;
            String strC = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
            dhqaVar.d = null;
            dhqaVar.c = 3;
        }
        dhri dhriVar3 = this.a;
        String strC2 = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
        dhqaVar.d = dhnvVar;
        dhqaVar.c = 2;
        if (dhriVar3.b(strC2) != fcylVar) {
            dhri dhriVar22 = this.a;
            String strC3 = dhpw.c("moirai_persephone_scheduled_sync", dhnvVar);
            dhqaVar.d = null;
            dhqaVar.c = 3;
        }
        return fcylVar;
    }
}
