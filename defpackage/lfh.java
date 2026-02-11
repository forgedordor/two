package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lfh extends fcyy implements fdat {
    int a;
    final /* synthetic */ View b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lfh(View view, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lfh) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (r4 == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdexVar = (fdex) this.c;
            View view = this.b;
            this.c = fdexVar;
            this.a = 1;
            if (fdexVar.a(view, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdexVar = (fdex) this.c;
        fctl.b(obj);
        View view2 = this.b;
        if (view2 instanceof ViewGroup) {
            lfg lfgVar = new lfg((ViewGroup) view2);
            this.c = null;
            this.a = 2;
            Object objB = fdexVar.b(lfgVar.a(), this);
            if (objB != fcylVar) {
                objB = fctx.a;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        lfh lfhVar = new lfh(this.b, fcxyVar);
        lfhVar.c = obj;
        return lfhVar;
    }
}
