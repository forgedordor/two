package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxwg implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ cxwj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxwg(cxwj cxwjVar) {
        this.a = cxwjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, final int i, long j) {
        eijx.f(new Runnable() { // from class: cxwf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                if (i2 > 0) {
                    cxwg cxwgVar = this.a;
                    aumj aumjVarB = aumj.b(i2 - 1);
                    aumjVarB.getClass();
                    cxwgVar.a.c.S(aumjVarB);
                }
            }
        }, this.a.d);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
