package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkiz implements PointerInputEventHandler {
    final /* synthetic */ dkkr a;
    final /* synthetic */ hox b;
    final /* synthetic */ kji c;
    final /* synthetic */ iqa d;
    final /* synthetic */ hox e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkiz(dkkr dkkrVar, hox hoxVar, kji kjiVar, iqa iqaVar, hox hoxVar2) {
        this.a = dkkrVar;
        this.b = hoxVar;
        this.c = kjiVar;
        this.d = iqaVar;
        this.e = hoxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) {
        Object objB;
        final hox hoxVar = this.e;
        fdap fdapVar = new fdap() { // from class: dkiy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                hoxVar.b(Float.valueOf(dkke.a(((Float) obj).floatValue())));
                return fctx.a;
            }
        };
        fdae fdaeVar = this.a.n;
        if (fdaeVar == null) {
            objB = fctx.a;
        } else {
            objB = dvn.b(isnVar, new dkjy(this.b, fdapVar, new fdce(), fdaeVar, this.c, this.d, null), fcxyVar);
            if (objB != fcyl.a) {
            }
        }
        return objB == fcyl.a ? objB : fctx.a;
    }
}
