package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmnc extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dmng c;
    final /* synthetic */ Uri d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmnc(dmng dmngVar, Uri uri, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dmngVar;
        this.d = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmnc) c((fdos) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(1:(1:(1:(3:7|41|42)(2:8|52))(4:9|54|10|38))(1:14))(3:15|(0)|53)|17|56|18|(10:20|(1:22)(1:23)|24|(1:26)|27|(1:29)|30|(1:32)|33|(3:35|(2:37|38)|53)(2:43|44))(2:45|46)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0104, code lost:
    
        if (defpackage.fdin.a(r0, r5, r16) != r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        final fdos fdosVar;
        Object ckaVar;
        Object objC;
        AssetFileDescriptor assetFileDescriptor;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            fdosVar = (fdos) this.e;
            ckaVar = new cka();
            dmng dmngVar = this.c;
            Uri uri = this.d;
            this.e = fdosVar;
            this.a = ckaVar;
            this.b = 1;
            objC = dmngVar.g.c(uri, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            ckaVar = this.a;
            fdosVar = (fdos) this.e;
            fctl.b(obj);
            objC = obj;
        } else {
            if (i != 2) {
                if (i == 3) {
                    fctl.b(obj);
                    return fctx.a;
                }
                Throwable th = (Throwable) this.e;
                fctl.b(obj);
                throw th;
            }
            assetFileDescriptor = (AssetFileDescriptor) this.e;
            try {
                fctl.b(obj);
                fcyh fcyhVarPlus = this.c.e.hE().plus(fdmk.a);
                dmnb dmnbVar = new dmnb(assetFileDescriptor, null);
                this.e = null;
                this.b = 3;
            } catch (Throwable th2) {
                th = th2;
                fcyh fcyhVarPlus2 = this.c.e.hE().plus(fdmk.a);
                dmnb dmnbVar2 = new dmnb(assetFileDescriptor, null);
                this.e = th;
                this.a = null;
                this.b = 4;
                if (fdin.a(fcyhVarPlus2, dmnbVar2, this) != fcylVar) {
                    return fcylVar;
                }
                throw th;
            }
        }
        AssetFileDescriptor assetFileDescriptor2 = (AssetFileDescriptor) objC;
        ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptor2.getParcelFileDescriptor();
        bwo bwoVar = new bwo();
        bwoVar.a = 0L;
        bwoVar.a(0L);
        lcg.j(parcelFileDescriptor, "File descriptor can't be null.");
        if (parcelFileDescriptor == null) {
            throw new NullPointerException("Null parcelFileDescriptor");
        }
        bwoVar.c = parcelFileDescriptor;
        final dmng dmngVar2 = this.c;
        long millis = dmngVar2.j.b.toMillis();
        if (millis < 0) {
            z = false;
        }
        lcg.b(z, "The specified duration limit can't be negative.");
        bwoVar.a(millis);
        String strConcat = bwoVar.a == null ? " fileSizeLimit" : "";
        if (bwoVar.b == null) {
            strConcat = strConcat.concat(" durationLimitMillis");
        }
        if (bwoVar.c == null) {
            strConcat = strConcat.concat(" parcelFileDescriptor");
        }
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        bwoVar.a.longValue();
        dmngVar2.f.o(new bxf(new bwp(bwoVar.b.longValue(), bwoVar.c)), (cka) ckaVar, dmngVar2.c, new fdap() { // from class: dmmz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                fdos fdosVar2 = fdosVar;
                dmri dmriVar = (dmri) obj2;
                fdoj.a(fdosVar2, dmriVar);
                if (dmriVar instanceof dmrd) {
                    fdosVar2.e(null);
                }
                return fctx.a;
            }
        });
        fdae fdaeVar = new fdae() { // from class: dmna
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dmngVar2.f.p();
                return fctx.a;
            }
        };
        this.e = assetFileDescriptor2;
        this.a = null;
        this.b = 2;
        if (fdor.b(fdosVar, fdaeVar, this) != fcylVar) {
            assetFileDescriptor = assetFileDescriptor2;
            fcyh fcyhVarPlus3 = this.c.e.hE().plus(fdmk.a);
            dmnb dmnbVar3 = new dmnb(assetFileDescriptor, null);
            this.e = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dmnc dmncVar = new dmnc(this.c, this.d, fcxyVar);
        dmncVar.e = obj;
        return dmncVar;
    }
}
