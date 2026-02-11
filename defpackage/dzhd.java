package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzhd implements dzhg {
    public final diep a;
    public final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzhd(diep diepVar, fcsu fcsuVar) {
        this.a = diepVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzhg
    public final ListenableFuture<dzgw> a() {
        return eork.i(new dzhc(this));
    }
}
