package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rj extends tu {
    final /* synthetic */ rq a;
    final /* synthetic */ ru b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(ru ruVar, View view, rq rqVar) {
        super(view);
        this.b = ruVar;
        this.a = rqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tu
    public final ot a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tu
    public final boolean b() {
        ru ruVar = this.b;
        if (ruVar.b.x()) {
            return true;
        }
        ruVar.b();
        return true;
    }
}
