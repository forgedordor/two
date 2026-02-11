package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvre implements ehaw {
    final /* synthetic */ bvsb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvre(bvsb bvsbVar) {
        this.a = bvsbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return bvqt.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        bvsb bvsbVar = this.a;
        return auvw.c(bvsbVar.c, fcyi.a, fdjz.a, new bvrd(bvsbVar, null));
    }
}
