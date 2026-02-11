package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hho implements PointerInputEventHandler {
    final /* synthetic */ hcj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hho(hcj hcjVar) {
        this.a = hcjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        Object objA = fdjy.a(new hhn(isnVar, this.a, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
