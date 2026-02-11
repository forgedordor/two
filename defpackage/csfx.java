package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csfx extends fcyz implements fdat {
    int a;
    final /* synthetic */ csgc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csfx(csgc csgcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = csgcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csfx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        AtomicReference atomicReference;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ListenableFuture listenableFutureA = this.b.b.a();
            listenableFutureA.getClass();
            this.a = 1;
            obj = fdxs.c(listenableFutureA, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        obj.getClass();
        ezba ezbaVar = (ezba) obj;
        int i2 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfw ekfwVar2 = new ekfw();
        for (ezay ezayVar : ezbaVar.c) {
            int i3 = ezayVar.c;
            ezax ezaxVarB = ezax.b(i3);
            if (ezaxVarB == null) {
                ezaxVarB = ezax.UNRECOGNIZED;
            }
            if (ezaxVarB == ezax.RCS) {
                ekfwVar.h(ezayVar.b);
            } else {
                ezax ezaxVarB2 = ezax.b(i3);
                if (ezaxVarB2 == null) {
                    ezaxVarB2 = ezax.UNRECOGNIZED;
                }
                if (ezaxVarB2 == ezax.PROTOCOL_UNSPECIFIED) {
                }
            }
            int i4 = ezayVar.c;
            ezax ezaxVarB3 = ezax.b(i4);
            if (ezaxVarB3 == null) {
                ezaxVarB3 = ezax.UNRECOGNIZED;
            }
            if (ezaxVarB3 != ezax.XMS) {
                ezax ezaxVarB4 = ezax.b(i4);
                if (ezaxVarB4 == null) {
                    ezaxVarB4 = ezax.UNRECOGNIZED;
                }
                if (ezaxVarB4 == ezax.PROTOCOL_UNSPECIFIED) {
                }
            }
            ekfwVar2.h(ezayVar.b);
        }
        String str = ezbaVar.b;
        str.getClass();
        ekgb ekgbVarG = ekfwVar.g();
        ekgbVarG.getClass();
        ekgb ekgbVarG2 = ekfwVar2.g();
        ekgbVarG2.getClass();
        csfn csfnVar = new csfn(str, ekgbVarG, ekgbVarG2);
        ekrw ekrwVarH = csgc.a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore$current$2$1", "invokeSuspend", 83, "TemplatesStore.kt")).t("cache miss! load and set cached templates at version %s", csfnVar.a);
        csgc csgcVar = this.b;
        csfo csfoVar = csfo.a;
        do {
            atomicReference = csgcVar.c;
            if (atomicReference.compareAndSet(csfoVar, csfnVar)) {
                break;
            }
        } while (atomicReference.get() == csfoVar);
        return csfnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csfx(this.b, fcxyVar);
    }
}
