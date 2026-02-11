package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgtn implements ehaw {
    final /* synthetic */ cgum a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgtn(cgum cgumVar) {
        this.a = cgumVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return cgum.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* bridge */ /* synthetic */ ListenableFuture b() {
        cgum cgumVar = this.a;
        return auvw.c(cgumVar.c, fcyi.a, fdjz.a, new cgtm(cgumVar, null));
    }
}
