package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajkh implements ehwh {
    public final fcsu a;
    public final ajjz b;
    public final eksp c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajkh(fcsu fcsuVar, ajjz ajjzVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = ajjzVar;
        this.d = fdjxVar;
        this.c = eksp.c("BugleCobalt");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new ajkg(this, null));
    }
}
