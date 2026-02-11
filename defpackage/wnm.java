package defpackage;

import android.net.Uri;
import android.util.Size;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wnm implements wms {
    private final xak a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wnm(xak xakVar) {
        this.a = xakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvr vvrVar, wmv wmvVar, String str, fcxy fcxyVar) throws Throwable {
        wnk wnkVar;
        String strA;
        doau doauVar;
        Object obj;
        if (fcxyVar instanceof wnk) {
            wnkVar = (wnk) fcxyVar;
            int i = wnkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wnkVar.d = i - Integer.MIN_VALUE;
            } else {
                wnkVar = new wnk(this, fcxyVar);
            }
        }
        Object obj2 = wnkVar.b;
        Object obj3 = fcyl.a;
        int i2 = wnkVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            dltd dltdVar = vvrVar.a;
            if (!(dltdVar instanceof doyt)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            doau doauVar2 = (doau) doij.d((dohr) dltdVar, wmvVar.c.a, wmvVar.b, wmvVar.d);
            String str2 = doauVar2.b;
            dohm dohmVar = doauVar2.a;
            Uri uri = Uri.parse(str2);
            strA = dogh.a(dohmVar).a();
            wnkVar.e = vvrVar;
            wnkVar.f = doauVar2;
            wnkVar.a = uri;
            wnkVar.g = strA;
            wnkVar.d = 1;
            Object objB = b(uri, vvrVar, wmvVar, wnkVar);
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
            String str3 = wnkVar.g;
            obj = wnkVar.a;
            doauVar = wnkVar.f;
            vvr vvrVar2 = wnkVar.e;
            fctl.b(obj2);
            strA = str3;
            vvrVar = vvrVar2;
        }
        return new wno(new wny(strA, (Uri) obj2, new Size(doauVar.c, doauVar.d), vvrVar.b.b), (Uri) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, vvr vvrVar, wmv wmvVar, fcxy fcxyVar) throws Throwable {
        wnl wnlVar;
        if (fcxyVar instanceof wnl) {
            wnlVar = (wnl) fcxyVar;
            int i = wnlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wnlVar.c = i - Integer.MIN_VALUE;
            } else {
                wnlVar = new wnl(this, fcxyVar);
            }
        }
        Object objA = wnlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wnlVar.c;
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
                wnlVar.c = 1;
                objA = xah.a(xakVar, uri, wnlVar);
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
            throw new wmt("Failed to download sticker attachment", e);
        }
    }
}
