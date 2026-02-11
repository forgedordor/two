package defpackage;

import com.google.android.libraries.compose.ui.composable.HugoHostFragment;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpdd implements fdpm {
    final /* synthetic */ HugoHostFragment a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpdd(HugoHostFragment hugoHostFragment) {
        this.a = hugoHostFragment;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        dpyt dpytVar = (dpyt) obj;
        dpyu dpyuVar = this.a.ah;
        if (dpyuVar == null) {
            return fctx.a;
        }
        Object objM = dpyuVar.m(dpytVar);
        return objM == fcyl.a ? objM : fctx.a;
    }
}
