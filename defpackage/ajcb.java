package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajcb implements ajbu {
    public final lkb a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final fdjx e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajcb(fdjx fdjxVar, lkb lkbVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fdjxVar.getClass();
        lkbVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.e = fdjxVar;
        this.a = lkbVar;
        this.f = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ajbu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ajbw ajbwVar;
        Integer num;
        if (fcxyVar instanceof ajbw) {
            ajbwVar = (ajbw) fcxyVar;
            int i = ajbwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajbwVar.c = i - Integer.MIN_VALUE;
            } else {
                ajbwVar = new ajbw(this, fcxyVar);
            }
        }
        Object objA = ajbwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajbwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e.hE());
            ajbv ajbvVar = new ajbv(null, this);
            ajbwVar.c = 1;
            objA = fdin.a(fcyhVarA, ajbvVar, ajbwVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = ajbwVar.d;
            fctl.b(objA);
            objA.getClass();
            for (Object obj : (Iterable) objA) {
                int iA = ((efwo) obj).a();
                if (num != null && iA == num.intValue()) {
                    return obj;
                }
            }
            return null;
        }
        fctl.b(objA);
        Integer num2 = (Integer) objA;
        ListenableFuture listenableFutureE = ((egbf) this.f.b()).e();
        ajbwVar.d = num2;
        ajbwVar.c = 2;
        Object objC = fdxs.c(listenableFutureE, ajbwVar);
        if (objC != fcylVar) {
            num = num2;
            objA = objC;
            objA.getClass();
            while (r8.hasNext()) {
            }
            return null;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajbu
    public final void b(efwo efwoVar) {
        auvw.k(this.e, null, null, new ajca(this, efwoVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajbu
    public final void c() {
        auvw.k(this.e, null, null, new ajby(this, null), 3);
    }
}
