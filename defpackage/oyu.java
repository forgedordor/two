package defpackage;

import android.content.DialogInterface;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oyu implements DialogInterface.OnMultiChoiceClickListener {
    final /* synthetic */ oyv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oyu(oyv oyvVar) {
        this.a = oyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        oyv oyvVar = this.a;
        if (z) {
            oyvVar.ah = oyvVar.ag.add(oyvVar.aj[i].toString()) | oyvVar.ah;
        } else {
            oyvVar.ah = oyvVar.ag.remove(oyvVar.aj[i].toString()) | oyvVar.ah;
        }
    }
}
