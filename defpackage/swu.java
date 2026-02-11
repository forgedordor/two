package defpackage;

import android.os.ParcelFileDescriptor;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class swu extends fcyz implements fdat {
    int a;
    final /* synthetic */ swv b;
    final /* synthetic */ ParcelFileDescriptor c;
    final /* synthetic */ int d;
    final /* synthetic */ int e;
    final /* synthetic */ String f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swu(swv swvVar, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = swvVar;
        this.c = parcelFileDescriptor;
        this.d = i;
        this.e = i2;
        this.f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((swu) c((fdos) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x005d, code lost:
    
        if (defpackage.fdor.b(r1, new defpackage.fdoo(), r13) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdos fdosVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdosVar = (fdos) this.g;
            swv swvVar = this.b;
            fdoa fdoaVarA = fdod.a(-2, 0, 6);
            auvw.k(fdosVar, swvVar.c, null, new sws(fdoaVarA, fdosVar, null), 2);
            ParcelFileDescriptor parcelFileDescriptor = this.c;
            int i2 = this.d;
            int i3 = this.e;
            String str = this.f;
            fcyh fcyhVarA = eicg.a(swvVar.b);
            swt swtVar = new swt(null, swvVar, fdoaVarA, parcelFileDescriptor, i2, i3, str);
            this.g = fdosVar;
            this.a = 1;
            if (fdin.a(fcyhVarA, swtVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdosVar = (fdos) this.g;
        fctl.b(obj);
        this.g = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        swu swuVar = new swu(this.b, this.c, this.d, this.e, this.f, fcxyVar);
        swuVar.g = obj;
        return swuVar;
    }
}
