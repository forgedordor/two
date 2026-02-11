package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jmw extends fdbr implements fdap {
    final /* synthetic */ int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmw(int i) {
        super(1);
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(((View) obj).getId() == this.a);
    }
}
