package defpackage;

import android.content.Intent;
import android.net.Uri;
import j$.util.Optional;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zsd extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ztv e;
    final /* synthetic */ String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsd(ztv ztvVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = ztvVar;
        this.f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zsd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011e, code lost:
    
        if (r2.h((defpackage.dnvg) r13, r12) != r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dnvi dnviVar;
        abvd abvdVar;
        dnwx dnwxVar;
        Uri uri;
        Uri uri2;
        dnwx dnwxVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            ztv ztvVar = this.e;
            Object objB = ztvVar.y.b();
            objB.getClass();
            dnviVar = (dnvi) fdct.b((Optional) objB);
            if (dnviVar != null) {
                Object objB2 = ztvVar.z.b();
                objB2.getClass();
                abvd abvdVar2 = (abvd) fdct.b((Optional) objB2);
                if (abvdVar2 != null) {
                    Object objB3 = ztvVar.A.b();
                    objB3.getClass();
                    dnwx dnwxVar3 = (dnwx) fdct.b((Optional) objB3);
                    if (dnwxVar3 != null) {
                        Intent intentPutExtra = new Intent("com.google.chat.smartmessaging.penpal.EMOTIFY").putExtra("image_uri", this.f);
                        intentPutExtra.getClass();
                        cczi ccziVar = crbf.aM;
                        if (((Number) ccziVar.e()).floatValue() > 0.0f) {
                            Object objE = ccziVar.e();
                            objE.getClass();
                            intentPutExtra.putExtra("small_segment_ratio", ((Number) objE).floatValue());
                        }
                        agau agauVar = new agau("SmartActionEmotifyResult", new aeo(), intentPutExtra);
                        afzc afzcVar = (afzc) ztvVar.s.b();
                        this.a = dnviVar;
                        this.b = abvdVar2;
                        this.c = dnwxVar3;
                        this.d = 1;
                        obj = afzcVar.f(agauVar, this);
                        if (obj != fcylVar) {
                            abvdVar = abvdVar2;
                            dnwxVar = dnwxVar3;
                        }
                        return fcylVar;
                    }
                }
            }
            return fctx.a;
        }
        if (i == 1) {
            dnwxVar = (dnwx) this.c;
            abvdVar = (abvd) this.b;
            dnviVar = (dnvi) this.a;
            fctl.b(obj);
        } else {
            if (i != 2) {
                dnwxVar2 = (dnwx) this.a;
                fctl.b(obj);
                dnwxVar2.a();
                return fctx.a;
            }
            Uri uri3 = (Uri) this.c;
            dnwx dnwxVar4 = (dnwx) this.b;
            abvdVar = (abvd) this.a;
            fctl.b(obj);
            uri2 = uri3;
            dnwxVar = dnwxVar4;
            if (obj != null) {
                Objects.toString(uri2);
                throw new IllegalStateException("Can't create sticker from ".concat(String.valueOf(uri2)));
            }
            abvdVar.d(dnww.c);
            ztv ztvVar2 = this.e;
            this.a = dnwxVar;
            this.b = null;
            this.c = null;
            this.d = 3;
        }
        adh adhVar = (adh) obj;
        Intent intent = adhVar.b;
        if (intent == null) {
            uri = null;
            abvdVar.a(dnwy.d);
            if (uri == null) {
                this.a = abvdVar;
                this.b = dnwxVar;
                this.c = uri;
                this.d = 2;
                Object objB4 = dnviVar.b(uri, this);
                if (objB4 != fcylVar) {
                    uri2 = uri;
                    obj = objB4;
                    if (obj != null) {
                    }
                }
                return fcylVar;
            }
            abvdVar.d(dnww.a);
            dnwxVar2 = dnwxVar;
        } else {
            if (adhVar.a != -1) {
                intent = null;
            }
            if (intent != null) {
                uri = (Uri) intent.getParcelableExtra("resultKey");
            }
            abvdVar.a(dnwy.d);
            if (uri == null) {
            }
        }
        dnwxVar2.a();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zsd(this.e, this.f, fcxyVar);
    }
}
