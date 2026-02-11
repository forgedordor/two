package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caad implements caap {
    private final caah a;
    private final awlc b;
    private final caag c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caad(caah caahVar, awlc awlcVar) {
        this.a = caahVar;
        this.b = awlcVar;
        this.c = caahVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caap
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, cayy cayyVar, caas caasVar, Exception exc, fcxy fcxyVar) {
        return b((bzzy) obj, obj2, cayyVar, exc, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bzzy bzzyVar, Object obj, cayy cayyVar, Exception exc, fcxy fcxyVar) throws Throwable {
        caac caacVar;
        if (fcxyVar instanceof caac) {
            caacVar = (caac) fcxyVar;
            int i = caacVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caacVar.c = i - Integer.MIN_VALUE;
            } else {
                caacVar = new caac(this, fcxyVar);
            }
        }
        caac caacVar2 = caacVar;
        Object obj2 = caacVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = caacVar2.c;
        if (i2 == 0) {
            fctl.b(obj2);
            caag caagVar = this.c;
            caacVar2.c = 1;
            if (caagVar.b(bzzyVar, obj, cayyVar, exc, caacVar2) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        this.b.d(new Consumer() { // from class: caab
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj3) {
                caiq caiqVar = (caiq) obj3;
                caiqVar.getClass();
                caiqVar.s();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return fctx.a;
    }
}
