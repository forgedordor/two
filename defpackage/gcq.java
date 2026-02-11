package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gcq implements PointerInputEventHandler {
    final /* synthetic */ gcw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gcq(gcw gcwVar) {
        this.a = gcwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        final gcw gcwVar = this.a;
        Object objH = duh.h(isnVar, new fdap() { // from class: dtn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return fctx.a;
            }
        }, new fdae() { // from class: gcm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                gcw gcwVar2 = gcwVar;
                fdil.d(gcwVar2.E(), null, null, new gco(gcwVar2, null), 3);
                return fctx.a;
            }
        }, new fdae() { // from class: dtj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, new fdat() { // from class: gcn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                gcw gcwVar2 = gcwVar;
                fdil.d(gcwVar2.E(), null, null, new gcp(gcwVar2, (ihs) obj2, null), 3);
                return fctx.a;
            }
        }, fcxyVar);
        return objH == fcyl.a ? objH : fctx.a;
    }
}
