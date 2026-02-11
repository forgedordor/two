package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvom implements ehaw {
    final /* synthetic */ bvoq a;
    final /* synthetic */ efwo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvom(bvoq bvoqVar, efwo efwoVar) {
        this.a = bvoqVar;
        this.b = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return bvpf.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        bvoq bvoqVar = this.a;
        return auvw.c(bvoqVar.h, fcyi.a, fdjz.a, new bvol(bvoqVar, this.b, null));
    }
}
