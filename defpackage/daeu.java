package defpackage;

import android.content.Context;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daeu extends wv {
    public final daer s;
    public dacs t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daeu(Context context, View view, lvc lvcVar) {
        super(view);
        daer daerVar = new daer(context, lvcVar, new daet());
        this.s = daerVar;
        daerVar.a(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void C() {
        this.s.c();
        dacs dacsVar = this.t;
        if (dacsVar != null) {
            dacsVar.m();
            this.t = null;
        }
    }
}
