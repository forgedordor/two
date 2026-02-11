package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yfb implements PointerInputEventHandler {
    final /* synthetic */ fdjx a;
    final /* synthetic */ ddp b;
    final /* synthetic */ yen c;
    final /* synthetic */ hsf d;
    final /* synthetic */ hrg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yfb(fdjx fdjxVar, hrg hrgVar, ddp ddpVar, yen yenVar, hsf hsfVar) {
        this.a = fdjxVar;
        this.e = hrgVar;
        this.b = ddpVar;
        this.c = yenVar;
        this.d = hsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r1 == r3) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(isn isnVar, fcxy<? super fctx> fcxyVar) throws Throwable {
        yfa yfaVar;
        isn isnVar2 = isnVar;
        if (fcxyVar instanceof yfa) {
            yfaVar = (yfa) fcxyVar;
            int i = yfaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yfaVar.c = i - Integer.MIN_VALUE;
            } else {
                yfaVar = new yfa(this, fcxyVar);
            }
        }
        yfa yfaVar2 = yfaVar;
        Object obj = yfaVar2.a;
        Object obj2 = fcyl.a;
        int i2 = yfaVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            ygk ygkVar = new ygk(this.a, this.e, this.b, this.c.h);
            yfaVar2.d = (ito) isnVar2;
            yfaVar2.c = 1;
            Object objB = dvn.b(isnVar2, new ygh(ygkVar.a, ygkVar.b, ygkVar.d, ygkVar.c, null), yfaVar2);
            if (objB != obj2) {
                objB = fctx.a;
            }
            if (objB != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        isnVar2 = yfaVar2.d;
        fctl.b(obj);
        isn isnVar3 = isnVar2;
        if (((Boolean) this.d.a()).booleanValue()) {
            final fdjx fdjxVar = this.a;
            final ddp ddpVar = this.b;
            final fdae fdaeVar = new fdae() { // from class: yey
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    auvw.k(fdjxVar, null, null, new yez(ddpVar, null), 3);
                    return fctx.a;
                }
            };
            yfaVar2.d = null;
            yfaVar2.c = 2;
            Object objI = dzm.i(isnVar3, null, null, null, new fdap() { // from class: yeq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    fdaeVar.invoke();
                    return fctx.a;
                }
            }, yfaVar2, 7);
            if (objI != obj2) {
                objI = fctx.a;
            }
        }
        return fctx.a;
    }
}
