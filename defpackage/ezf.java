package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ezf implements PointerInputEventHandler {
    final /* synthetic */ fbh a;
    final /* synthetic */ fmx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ezf(fbh fbhVar, fmx fmxVar) {
        this.a = fbhVar;
        this.b = fmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        Object objA = fdjy.a(new eze(isnVar, this.a, this.b, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
