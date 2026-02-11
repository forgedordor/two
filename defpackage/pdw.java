package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: PG */
/* loaded from: classes.dex */
final /* synthetic */ class pdw extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pdw(Object obj) {
        super(1, obj, pdz.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Set setA;
        Set set = (Set) obj;
        set.getClass();
        pdz pdzVar = (pdz) this.g;
        ReentrantLock reentrantLock = pdzVar.d;
        reentrantLock.lock();
        try {
            List<peh> listAo = fcva.ao(pdzVar.c.values());
            reentrantLock.unlock();
            for (peh pehVar : listAo) {
                int[] iArr = pehVar.b;
                int length = iArr.length;
                if (length != 0) {
                    int i = 0;
                    if (length != 1) {
                        fcxk fcxkVar = new fcxk();
                        int i2 = 0;
                        while (i < length) {
                            int i3 = i2 + 1;
                            if (set.contains(Integer.valueOf(iArr[i]))) {
                                fcxkVar.add(pehVar.c[i2]);
                            }
                            i++;
                            i2 = i3;
                        }
                        setA = fcwm.a(fcxkVar);
                    } else {
                        setA = set.contains(Integer.valueOf(iArr[0])) ? pehVar.d : fcvq.a;
                    }
                }
                if (!setA.isEmpty()) {
                    pehVar.a.a(setA);
                }
            }
            return fctx.a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
