package defpackage;

import android.net.Uri;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vjk extends fcyz implements fdat {
    int a;
    final /* synthetic */ vjl b;
    final /* synthetic */ fdap c;
    final /* synthetic */ ajlt d;
    final /* synthetic */ amvx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjk(vjl vjlVar, fdap fdapVar, ajlt ajltVar, amvx amvxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = vjlVar;
        this.c = fdapVar;
        this.d = ajltVar;
        this.e = amvxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((vjk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (r5 == r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            if (((Boolean) obj).booleanValue()) {
                this.b.b(this.d, this.c);
                return fctx.a;
            }
            this.c.invoke(this.d);
            return fctx.a;
        }
        vjl vjlVar = this.b;
        csmf csmfVar = (csmf) vjlVar.c.b();
        this.a = 1;
        obj = csmfVar.c(vjlVar.d, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (!((csmb) obj).a) {
            this.c.invoke(this.d);
        }
        amvx amvxVar = amvx.DISPLAY_AND_ALLOW_HIDING;
        Set setD = fcwm.d(amvx.DISPLAY_BUT_UNPROCESSESED, amvxVar, amvx.PROCESSING);
        amvx amvxVar2 = this.e;
        if (!setD.contains(amvxVar2)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (amvxVar2 == amvxVar) {
            this.b.b(this.d, this.c);
            return fctx.a;
        }
        cslj csljVar = (cslj) this.b.b.b();
        Uri uriE = ((amvy) this.d.g()).e();
        this.a = 2;
        obj = csljVar.a(uriE, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new vjk(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
