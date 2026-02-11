package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dijq implements PointerInputEventHandler {
    final /* synthetic */ List a;
    final /* synthetic */ hox b;
    final /* synthetic */ hox c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dijq(List list, hox hoxVar, hox hoxVar2) {
        this.a = list;
        this.b = hoxVar;
        this.c = hoxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        Object objC = dijr.c(isnVar, dijr.b(this.b), dijr.a(this.c), this.a, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }
}
