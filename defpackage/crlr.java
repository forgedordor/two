package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crlr implements ehwh {
    public final crif a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crlr(fdjx fdjxVar, crif crifVar) {
        fdjxVar.getClass();
        crifVar.getClass();
        this.b = fdjxVar;
        this.a = crifVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new crlq(this, null));
    }
}
