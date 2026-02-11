package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edvy implements edvw {
    private final dyyv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edvy(dyyv dyyvVar) {
        dyyvVar.getClass();
        this.a = dyyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.edvw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        edvx edvxVar;
        if (fcxyVar instanceof edvx) {
            edvxVar = (edvx) fcxyVar;
            int i = edvxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                edvxVar.c = i - Integer.MIN_VALUE;
            } else {
                edvxVar = new edvx(this, fcxyVar);
            }
        }
        Object objC = edvxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = edvxVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = this.a.b(str);
            listenableFutureB.getClass();
            edvxVar.d = str;
            edvxVar.c = 1;
            objC = fdxs.c(listenableFutureB, edvxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = edvxVar.d;
            fctl.b(objC);
        }
        dyys dyysVar = (dyys) objC;
        if (dyysVar == null) {
            throw new IllegalArgumentException("GoogleOwner not on device");
        }
        String strD = dyysVar.d();
        if (strD == null) {
            throw new IllegalArgumentException("GoogleOwner missing name");
        }
        String strB = dyysVar.b();
        if (strB == null) {
            strB = dyysVar.c();
        }
        if (strB == null) {
            throw new IllegalArgumentException("GoogleOwner missing avatar");
        }
        String strB2 = dyysVar.b();
        if (strB2 != null && !fdgn.H(strB2)) {
            z = false;
        }
        return new edvv(str, strD, strB, z);
    }
}
