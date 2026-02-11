package defpackage;

import android.widget.TextView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpgh implements hnx {
    final /* synthetic */ dpfy a;
    final /* synthetic */ jfw b;
    final /* synthetic */ boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpgh(dpfy dpfyVar, jfw jfwVar, boolean z) {
        this.a = dpfyVar;
        this.b = jfwVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // defpackage.hnx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        jfw jfwVar = this.b;
        Object obj = jfwVar.a;
        boolean z = this.c;
        Boolean.valueOf(z).getClass();
        if (true != z) {
            obj = null;
        }
        dpfy dpfyVar = this.a;
        TextView textView = (TextView) obj;
        if (textView == null) {
            dpfyVar.a(null);
        } else {
            dpfw dpfwVar = (dpfw) dpfyVar.g.c(dpfy.a[0]);
            if (fdbq.f(dpfwVar != null ? dpfwVar.a : null, textView)) {
            }
        }
        dpfq dpfqVar = (dpfq) jfwVar.a;
        if (dpfqVar != null) {
            dpfqVar.h();
        }
        jfwVar.a = null;
    }
}
