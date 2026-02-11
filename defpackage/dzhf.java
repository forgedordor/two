package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzhf implements dzhg {
    final eygg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzhf(eygg<dznt> eyggVar) {
        this.a = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzhg
    public ListenableFuture<dzgw> a() {
        return eork.i(new dzhe(this));
    }
}
