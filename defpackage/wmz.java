package defpackage;

import android.net.Uri;
import android.util.Size;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wmz implements wms {
    private final xak a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wmz(xak xakVar) {
        this.a = xakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvr vvrVar, wmv wmvVar, String str, fcxy fcxyVar) throws Throwable {
        wmx wmxVar;
        String strA;
        doau doauVar;
        Object obj;
        if (fcxyVar instanceof wmx) {
            wmxVar = (wmx) fcxyVar;
            int i = wmxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wmxVar.d = i - Integer.MIN_VALUE;
            } else {
                wmxVar = new wmx(this, fcxyVar);
            }
        }
        Object obj2 = wmxVar.b;
        Object obj3 = fcyl.a;
        int i2 = wmxVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            dltd dltdVar = vvrVar.a;
            if (!(dltdVar instanceof dnyz)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            doau doauVar2 = (doau) doij.d((dohr) dltdVar, wmvVar.c.a, wmvVar.b, wmvVar.d);
            String str2 = doauVar2.b;
            dohm dohmVar = doauVar2.a;
            Uri uri = Uri.parse(str2);
            strA = dogh.a(dohmVar).a();
            wmxVar.e = vvrVar;
            wmxVar.f = doauVar2;
            wmxVar.a = uri;
            wmxVar.g = strA;
            wmxVar.d = 1;
            Object objB = b(uri, vvrVar, wmvVar, wmxVar);
            if (objB == obj3) {
                return obj3;
            }
            doauVar = doauVar2;
            obj2 = objB;
            obj = uri;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = wmxVar.g;
            obj = wmxVar.a;
            doauVar = wmxVar.f;
            vvr vvrVar2 = wmxVar.e;
            fctl.b(obj2);
            strA = str3;
            vvrVar = vvrVar2;
        }
        return new wno(new wnt(strA, (Uri) obj2, new Size(doauVar.c, doauVar.d), vvrVar.b.b), (Uri) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, vvr vvrVar, wmv wmvVar, fcxy fcxyVar) throws Throwable {
        wmy wmyVar;
        if (fcxyVar instanceof wmy) {
            wmyVar = (wmy) fcxyVar;
            int i = wmyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wmyVar.c = i - Integer.MIN_VALUE;
            } else {
                wmyVar = new wmy(this, fcxyVar);
            }
        }
        Object objA = wmyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wmyVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (vvrVar.b.c != null) {
                    Uri uri2 = vvrVar.b.c;
                    uri2.getClass();
                    return uri2;
                }
                if (!wmvVar.e) {
                    return uri;
                }
                xak xakVar = this.a;
                wmyVar.c = 1;
                objA = xah.a(xakVar, uri, wmyVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            return (Uri) objA;
        } catch (xai e) {
            throw new wmt("Failed to download GIF attachment", e);
        }
    }
}
