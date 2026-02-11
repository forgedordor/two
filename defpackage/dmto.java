package defpackage;

import android.view.ViewParent;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmto implements fdap {
    final /* synthetic */ dmtr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmto(dmtr dmtrVar) {
        this.a = dmtrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ((ViewParent) obj).getClass();
        return Boolean.valueOf(!fdbq.f(r2, this.a.a));
    }
}
