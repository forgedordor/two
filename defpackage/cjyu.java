package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjyu implements ehaw {
    final /* synthetic */ cjzf a;
    final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjyu(cjzf cjzfVar, String str) {
        this.a = cjzfVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return cjzf.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* bridge */ /* synthetic */ ListenableFuture b() {
        String str = this.b;
        cjzf cjzfVar = this.a;
        return auvw.c(cjzfVar.d, fcyi.a, fdjz.a, new cjyt(str, cjzfVar, null));
    }
}
