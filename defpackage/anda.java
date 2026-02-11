package defpackage;

import j$.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anda implements fdpm {
    final /* synthetic */ avad a;
    final /* synthetic */ andf b;
    final /* synthetic */ int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anda(avad avadVar, andf andfVar, int i) {
        this.a = avadVar;
        this.b = andfVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f0, code lost:
    
        if (defpackage.eooa.a(r1, r2) == r3) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ancz anczVar;
        long jA;
        andz andzVar;
        long jIncrementAndGet;
        int i;
        if (fcxyVar instanceof ancz) {
            anczVar = (ancz) fcxyVar;
            int i2 = anczVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anczVar.c = i2 - Integer.MIN_VALUE;
            } else {
                anczVar = new ancz(this, fcxyVar);
            }
        }
        Object objC = anczVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = anczVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            jA = this.a.a.a();
            ((Number) obj).intValue();
            andf andfVar = this.b;
            andzVar = andfVar.e;
            jIncrementAndGet = andzVar.c.incrementAndGet();
            ekrw ekrwVarH = andf.a.h();
            ekrwVarH.X(eksq.a, "BugleMapi");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/message/internal/OptimisticMessagePager$1$invokeSuspend$$inlined$collect$1", "emit", 97, "OptimisticMessagePager.kt")).s("refreshing cache from db at %d.", jIncrementAndGet);
            i = this.c;
            eiju eijuVarF = andfVar.b.f(null, i);
            AtomicReference atomicReference = andfVar.h;
            Object obj2 = atomicReference.get();
            ands andsVar = ands.a;
            if (fdbq.f(obj2, andsVar)) {
                eijuVarF.getClass();
                andt andtVar = new andt(eijuVarF, i);
                while (!atomicReference.compareAndSet(andsVar, andtVar) && atomicReference.get() == andsVar) {
                }
            }
            eijuVarF.getClass();
            anczVar.g = andzVar;
            anczVar.a = jA;
            anczVar.e = jIncrementAndGet;
            anczVar.f = i;
            anczVar.c = 1;
            objC = fdxs.c(eijuVarF, anczVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        i = anczVar.f;
        jIncrementAndGet = anczVar.e;
        jA = anczVar.a;
        andzVar = anczVar.g;
        fctl.b(objC);
        objC.getClass();
        andzVar.c(i, jIncrementAndGet, (andk) objC);
        this.b.f.c(true);
        avad avadVar = this.a;
        long jA2 = avadVar.a.a() - jA;
        Duration duration = avadVar.b;
        Duration durationOfMillis = Duration.ofMillis(jA2);
        if (duration.compareTo(durationOfMillis) > 0) {
            Duration durationMinus = duration.minus(durationOfMillis);
            anczVar.g = null;
            anczVar.c = 2;
        }
        return fctx.a;
    }
}
