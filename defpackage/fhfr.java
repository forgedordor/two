package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhfr implements ehaw {
    final /* synthetic */ fhft a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhfr(fhft fhftVar) {
        this.a = fhftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return cpxy.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        fhft fhftVar = this.a;
        return auvw.c(fhftVar.d, fcyi.a, fdjz.a, new fhfq(fhftVar, null));
    }
}
