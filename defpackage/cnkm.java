package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnkm implements ehwh {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final ekrg d;
    private final fcsu e;
    private final fdjx f;
    private final fdjx g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnkm(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fdjx fdjxVar, fdjx fdjxVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fdjxVar;
        this.g = fdjxVar2;
        this.d = ekrg.c("com/google/android/apps/messaging/shared/tachygram/synclet/TachygramPullMessagesSynclet");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.f, fcyi.a, fdjz.a, new cnkl(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cnkm cnkmVar, fcxy fcxyVar) {
        cnkk cnkkVar;
        if (fcxyVar instanceof cnkk) {
            cnkkVar = (cnkk) fcxyVar;
            int i = cnkkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnkkVar.c = i - Integer.MIN_VALUE;
            } else {
                cnkkVar = new cnkk(this, fcxyVar);
            }
        }
        Object objA = cnkkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnkkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cnkkVar.d = cnkmVar;
            cnkkVar.c = 1;
            objA = eicj.a(cnkmVar.g.hE(), new cnkj(cnkmVar, null), cnkkVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cnkmVar = cnkkVar.d;
            fctl.b(objA);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objA) {
            if (((dggw) cnkmVar.e.b()).v(((aubq) obj).d)) {
                arrayList.add(obj);
            }
        }
        return fcva.av(arrayList);
    }
}
