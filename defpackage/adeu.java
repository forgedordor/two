package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adeu implements View.OnClickListener {
    final /* synthetic */ adfc a;
    final /* synthetic */ adel b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adeu(adfc adfcVar, adel adelVar) {
        this.a = adfcVar;
        this.b = adelVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.c(this.b);
    }
}
