package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajcg {
    public final egbf a;
    public final ajdy b;
    public final ajch c;
    public final ajcd d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajcg(fdjx fdjxVar, egbf egbfVar, ajdy ajdyVar, ajch ajchVar, ajcd ajcdVar) {
        fdjxVar.getClass();
        egbfVar.getClass();
        ajdyVar.getClass();
        this.e = fdjxVar;
        this.a = egbfVar;
        this.b = ajdyVar;
        this.c = ajchVar;
        this.d = ajcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) {
        ajce ajceVar;
        if (fcxyVar instanceof ajce) {
            ajceVar = (ajce) fcxyVar;
            int i2 = ajceVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ajceVar.d = i2 - Integer.MIN_VALUE;
            } else {
                ajceVar = new ajce(this, fcxyVar);
            }
        }
        Object objC = ajceVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = ajceVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureE = this.a.e();
            ajceVar.a = i;
            ajceVar.d = 1;
            objC = fdxs.c(listenableFutureE, ajceVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = ajceVar.a;
            fctl.b(objC);
        }
        objC.getClass();
        for (Object obj : (Iterable) objC) {
            if (((efwo) obj).a() == i) {
                return obj;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        auvw.k(this.e, null, null, new ajcf(this, i, null), 3);
    }
}
