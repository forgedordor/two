package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcny implements fdpm {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ feav b;
    final /* synthetic */ fcnq c;
    final /* synthetic */ fbsm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcny(AtomicBoolean atomicBoolean, feav feavVar, fcnq fcnqVar, fbsm fbsmVar) {
        this.a = atomicBoolean;
        this.b = feavVar;
        this.c = fcnqVar;
        this.d = fbsmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095 A[PHI: r8
      0x0095: PHI (r8v7 java.lang.Object) = (r8v2 java.lang.Object), (r8v14 java.lang.Object) binds: [B:30:0x0093, B:16:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fcnx fcnxVar;
        feav feavVar;
        Object obj2;
        Object obj3;
        fcnq fcnqVar;
        feav feavVar2;
        feav feavVar3;
        Object obj4;
        Object obj5;
        if (fcxyVar instanceof fcnx) {
            fcnxVar = (fcnx) fcxyVar;
            int i = fcnxVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fcnxVar.e = i - Integer.MIN_VALUE;
            } else {
                fcnxVar = new fcnx(this, fcxyVar);
            }
        }
        Object obj6 = fcnxVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = fcnxVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj6);
                if (this.a.compareAndSet(false, true)) {
                    feavVar = this.b;
                    fbsm fbsmVar = this.d;
                    fcnxVar.a = obj;
                    fcnxVar.f = (feaz) feavVar;
                    fcnxVar.b = fbsmVar;
                    fcnxVar.e = 1;
                    if (feavVar.b(fcnxVar) != fcylVar) {
                        obj2 = obj;
                        obj3 = fbsmVar;
                    }
                } else {
                    fcnqVar = this.c;
                    fcnxVar.a = obj;
                    fcnxVar.f = null;
                    fcnxVar.b = null;
                    fcnxVar.e = 2;
                    if (fcnqVar.a(fcnxVar) != fcylVar) {
                        feavVar3 = this.b;
                        fbsm fbsmVar2 = this.d;
                        fcnxVar.a = obj;
                        fcnxVar.f = (feaz) feavVar3;
                        fcnxVar.b = fbsmVar2;
                        fcnxVar.e = 3;
                        if (feavVar3.b(fcnxVar) != fcylVar) {
                        }
                    }
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj5 = fcnxVar.b;
                    feavVar2 = fcnxVar.f;
                    obj4 = fcnxVar.a;
                    fctl.b(obj6);
                    try {
                        ((fbsm) obj5).e(obj4);
                        feavVar2.d();
                        return fctx.a;
                    } finally {
                    }
                }
                obj = fcnxVar.a;
                fctl.b(obj6);
                feavVar3 = this.b;
                fbsm fbsmVar22 = this.d;
                fcnxVar.a = obj;
                fcnxVar.f = (feaz) feavVar3;
                fcnxVar.b = fbsmVar22;
                fcnxVar.e = 3;
                if (feavVar3.b(fcnxVar) != fcylVar) {
                    obj4 = obj;
                    feavVar2 = feavVar3;
                    obj5 = fbsmVar22;
                    ((fbsm) obj5).e(obj4);
                    feavVar2.d();
                    return fctx.a;
                }
                return fcylVar;
            }
            obj3 = fcnxVar.b;
            feavVar = fcnxVar.f;
            obj2 = fcnxVar.a;
            fctl.b(obj6);
            ((fbsm) obj3).b(new fbrg());
            feavVar2.d();
            obj = obj2;
            fcnqVar = this.c;
            fcnxVar.a = obj;
            fcnxVar.f = null;
            fcnxVar.b = null;
            fcnxVar.e = 2;
            if (fcnqVar.a(fcnxVar) != fcylVar) {
            }
            return fcylVar;
        } finally {
        }
    }
}
