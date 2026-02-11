package defpackage;

import j$.time.Duration;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbjv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cbju cbjuVar;
        fdci fdciVar;
        long j;
        fdci fdciVar2;
        if (fcxyVar instanceof cbju) {
            cbjuVar = (cbju) fcxyVar;
            int i = cbjuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbjuVar.d = i - Integer.MIN_VALUE;
            } else {
                cbjuVar = new cbju(this, fcxyVar);
            }
        }
        Object obj = cbjuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbjuVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar3 = new fdci();
            long j2 = fdhi.a;
            long jNanoTime = System.nanoTime();
            cbjuVar.e = fdciVar3;
            cbjuVar.f = fdciVar3;
            cbjuVar.a = jNanoTime;
            cbjuVar.d = 1;
            Object objInvoke = fdapVar.invoke(cbjuVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
            fdciVar = fdciVar3;
            j = jNanoTime;
            obj = objInvoke;
            fdciVar2 = fdciVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = cbjuVar.a;
            fdciVar2 = cbjuVar.f;
            fdciVar = cbjuVar.e;
            fctl.b(obj);
        }
        fdciVar2.a = obj;
        long jG = fdhk.g(System.nanoTime() - j, fdhl.a);
        Object obj2 = fdciVar.a;
        obj2.getClass();
        Set setAv = fcva.av((Iterable) obj2);
        Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(jG), fdhi.d(jG));
        durationOfSeconds.getClass();
        return new cbjx(setAv, durationOfSeconds);
    }
}
