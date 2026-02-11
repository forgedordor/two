package defpackage;

import android.content.res.Resources;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vhi implements fdae {
    final /* synthetic */ vhr a;
    final /* synthetic */ zqw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vhi(vhr vhrVar, zqw zqwVar) {
        this.a = vhrVar;
        this.b = zqwVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: vhr.g(vhr, java.util.List, fdae):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        vhr vhrVar = this.a;
        vhrVar.e(this.b.a, false, new vhh(vhrVar.f));
        return fctx.a;
    }
}
