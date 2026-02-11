package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kao implements kci {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kao(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r7 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.kci
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kbh kbhVar, fcxy fcxyVar) throws Throwable {
        kan kanVar;
        Object obj;
        if (fcxyVar instanceof kan) {
            kanVar = (kan) fcxyVar;
            int i = kanVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kanVar.d = i - Integer.MIN_VALUE;
            } else {
                kanVar = new kan(this, fcxyVar);
            }
        }
        Object objM = kanVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = kanVar.d;
        if (i2 == 0) {
            fctl.b(objM);
            if (kbhVar instanceof kam) {
                kam kamVar = (kam) kbhVar;
                kal kalVar = kamVar.a;
                Context context = this.a;
                kanVar.d = 1;
                Object objB = kalVar.b(context, kamVar, kanVar);
                if (objB != fcylVar) {
                    return objB;
                }
            } else {
                if (!(kbhVar instanceof kcn)) {
                    Objects.toString(kbhVar);
                    throw new IllegalArgumentException("Unknown font type: ".concat(String.valueOf(kbhVar)));
                }
                kcn kcnVar = (kcn) kbhVar;
                Context context2 = this.a;
                kanVar.a = kbhVar;
                kanVar.d = 2;
                fdiu fdiuVar = new fdiu(fcym.c(kanVar), 1);
                fdiuVar.B();
                kyy.d(context2, kcnVar.a, new kap(fdiuVar, kcnVar));
                objM = fdiuVar.m();
                obj = kbhVar;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objM);
            return objM;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = kanVar.a;
        fctl.b(objM);
        obj = obj2;
        return kcm.a((Typeface) objM, ((kcn) obj).b, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kci
    public final /* bridge */ /* synthetic */ Object b(kbh kbhVar) {
        Object objA;
        Typeface typefaceA;
        if (kbhVar instanceof kam) {
            kam kamVar = (kam) kbhVar;
            return kamVar.a.a(this.a, kamVar);
        }
        if (!(kbhVar instanceof kcn)) {
            return null;
        }
        kcn kcnVar = (kcn) kbhVar;
        int i = kcnVar.c;
        if (kbv.a(0, 0)) {
            typefaceA = kaq.a(kcnVar, this.a);
        } else {
            if (!kbv.a(0, 1)) {
                if (kbv.a(0, 2)) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                String strB = kbv.b();
                Objects.toString(strB);
                throw new IllegalArgumentException("Unknown loading type ".concat(strB));
            }
            try {
                objA = kaq.a(kcnVar, this.a);
            } catch (Throwable th) {
                objA = fctl.a(th);
            }
            typefaceA = (Typeface) (true != (objA instanceof fctj) ? objA : null);
        }
        return kcm.a(typefaceA, kcnVar.b, this.a);
    }
}
