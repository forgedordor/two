package defpackage;

import android.text.format.Formatter;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wkg extends fcyz implements fdat {
    int a;
    final /* synthetic */ dlto b;
    final /* synthetic */ wkk c;
    final /* synthetic */ String d;
    final /* synthetic */ dike e;
    final /* synthetic */ int f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkg(dlto dltoVar, wkk wkkVar, String str, int i, dike dikeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dltoVar;
        this.c = wkkVar;
        this.d = str;
        this.f = i;
        this.e = dikeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wkg) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r14 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        if (r1.fO(r4, r13) != r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        String upperCase;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.g;
            upperCase = this.b.d;
            if (upperCase == null) {
                wkk wkkVar = this.c;
                String str = this.d;
                fcyh fcyhVarA = eicg.a(wkkVar.c);
                wkf wkfVar = new wkf(null, str);
                this.g = fdpmVar;
                this.a = 1;
                obj = fdin.a(fcyhVarA, wkfVar, this);
            } else {
                String str2 = upperCase;
                int i2 = this.f;
                wkk wkkVar2 = this.c;
                dila dilaVar = new dila(i2, str2, Formatter.formatFileSize(wkkVar2.b, this.b.c), str2, null, wkkVar2.f.a(), this.e, 16);
                this.g = null;
                this.a = 2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.g;
        fctl.b(obj);
        String str3 = (String) obj;
        if (str3 != null) {
            upperCase = str3.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            upperCase = this.d;
        }
        String str22 = upperCase;
        int i22 = this.f;
        wkk wkkVar22 = this.c;
        dila dilaVar2 = new dila(i22, str22, Formatter.formatFileSize(wkkVar22.b, this.b.c), str22, null, wkkVar22.f.a(), this.e, 16);
        this.g = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wkg wkgVar = new wkg(this.b, this.c, this.d, this.f, this.e, fcxyVar);
        wkgVar.g = obj;
        return wkgVar;
    }
}
