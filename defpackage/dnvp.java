package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.Telephony;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnvp implements dnvi {
    private static final dnce b = new dnce(0);
    public final dnwk a;
    private final Context c;
    private final dneq d;
    private final dncj e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnvp(dnwk dnwkVar, dner dnerVar, dncj dncjVar, Context context) {
        dncjVar.getClass();
        context.getClass();
        this.a = dnwkVar;
        this.e = dncjVar;
        this.c = context;
        this.d = dnerVar.a(new dnfv(31));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final Object a(fcxy fcxyVar) {
        dnwk dnwkVar = this.a;
        return dnwkVar.c.c("EmotifyDataService#stickerCount", new dnwj(dnwkVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final Object b(Uri uri, fcxy fcxyVar) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return g(string, uri, null, true, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final Object c(String str, fcxy fcxyVar) {
        dnwk dnwkVar = this.a;
        Object objC = dnwkVar.c.c("EmotifyDataService#delete", new dnvx(dnwkVar, str, null), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objC != fcylVar) {
            objC = fctx.a;
        }
        return objC == fcylVar ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final Object d(fcxy fcxyVar) {
        dnwk dnwkVar = this.a;
        return dnwkVar.c.c("EmotifyDataService#getCustomSticker", new dnwg(dnwkVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final fdpl e() {
        return fdqq.a(new dnvn(this.d.c(b), this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnvi
    public final Object f(String str, Uri uri, String str2, fcxy fcxyVar) {
        return g(str, uri, str2, false, fcxyVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: dneq.e(dneq, java.lang.Object, dnce, java.lang.String, fcxy, int):java.lang.Object */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, Uri uri, String str2, boolean z, fcxy fcxyVar) throws Throwable {
        dnvj dnvjVar;
        String str3;
        String str4;
        boolean z2;
        Uri uri2;
        Object obj;
        String str5;
        String str6;
        Object objI;
        dnvg dnvgVar;
        String str7;
        Object obj2;
        Object obj3;
        if (fcxyVar instanceof dnvj) {
            dnvjVar = (dnvj) fcxyVar;
            int i = dnvjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnvjVar.f = i - Integer.MIN_VALUE;
            } else {
                dnvjVar = new dnvj(this, fcxyVar);
            }
        }
        dnvj dnvjVar2 = dnvjVar;
        Object obj4 = dnvjVar2.d;
        Object obj5 = fcyl.a;
        int i2 = dnvjVar2.f;
        if (i2 == 0) {
            fctl.b(obj4);
            dnvjVar2.a = str;
            dnvjVar2.b = uri;
            str3 = str2;
            dnvjVar2.g = str3;
            dnvjVar2.c = z;
            dnvjVar2.f = 1;
            dnwk dnwkVar = this.a;
            Object objC = dnwkVar.c.c("EmotifyDataService#exists", new dnwa(dnwkVar, str, null), dnvjVar2);
            if (objC != obj5) {
                str4 = str;
                z2 = z;
                uri2 = uri;
                obj = objC;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(obj4);
                return obj4;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dnvg dnvgVar2 = (dnvg) dnvjVar2.a;
                    fctl.b(obj4);
                    return dnvgVar2;
                }
                dnvgVar = (dnvg) dnvjVar2.b;
                str7 = (String) dnvjVar2.a;
                fctl.b(obj4);
                obj3 = obj4;
                if (((Boolean) obj3).booleanValue()) {
                    return null;
                }
                dneq dneqVar = this.d;
                dnwt dnwtVar = new dnwt(str7);
                dnce dnceVar = dpil.aK;
                dnvjVar2.a = dnvgVar;
                dnvjVar2.b = null;
                dnvjVar2.f = 5;
                return dneq.e(dneqVar, dnwtVar, dnceVar, null, dnvjVar2, 12) == obj5 ? obj5 : dnvgVar;
            }
            z2 = dnvjVar2.c;
            str3 = (String) dnvjVar2.b;
            str6 = (String) dnvjVar2.a;
            fctl.b(obj4);
            obj2 = obj4;
            uri2 = (Uri) obj2;
            str5 = str6;
            boolean z3 = z2;
            String str8 = str3;
            String string = uri2.toString();
            string.getClass();
            dnvg dnvgVar3 = new dnvg(str5, string, str8, z3, null, null, null, 0, 0, 0L, null, null, 4080);
            dnvjVar2.a = str5;
            dnvjVar2.b = dnvgVar3;
            dnvjVar2.g = null;
            dnvjVar2.f = 4;
            objI = i(dnvgVar3, dnvjVar2);
            if (objI != obj5) {
                dnvgVar = dnvgVar3;
                str7 = str5;
                obj3 = objI;
                if (((Boolean) obj3).booleanValue()) {
                }
            }
        }
        z2 = dnvjVar2.c;
        str3 = dnvjVar2.g;
        uri2 = (Uri) dnvjVar2.b;
        str4 = (String) dnvjVar2.a;
        fctl.b(obj4);
        obj = obj4;
        if (((Boolean) obj).booleanValue()) {
            dnwk dnwkVar2 = this.a;
            dnvjVar2.a = null;
            dnvjVar2.b = null;
            dnvjVar2.g = null;
            dnvjVar2.f = 2;
            Object objC2 = dnwkVar2.c(str4, dnvjVar2);
            if (objC2 != obj5) {
                return objC2;
            }
        } else if (fdbq.f(uri2.getAuthority(), Telephony.Mms.CONTENT_URI.getAuthority())) {
            dnvjVar2.a = str4;
            dnvjVar2.b = str3;
            dnvjVar2.g = null;
            dnvjVar2.c = z2;
            dnvjVar2.f = 3;
            Object objH = h(uri2, dnvjVar2);
            if (objH != obj5) {
                str6 = str4;
                obj2 = objH;
                uri2 = (Uri) obj2;
                str5 = str6;
                boolean z32 = z2;
                String str82 = str3;
                String string2 = uri2.toString();
                string2.getClass();
                dnvg dnvgVar32 = new dnvg(str5, string2, str82, z32, null, null, null, 0, 0, 0L, null, null, 4080);
                dnvjVar2.a = str5;
                dnvjVar2.b = dnvgVar32;
                dnvjVar2.g = null;
                dnvjVar2.f = 4;
                objI = i(dnvgVar32, dnvjVar2);
                if (objI != obj5) {
                }
            }
        } else {
            str5 = str4;
            boolean z322 = z2;
            String str822 = str3;
            String string22 = uri2.toString();
            string22.getClass();
            dnvg dnvgVar322 = new dnvg(str5, string22, str822, z322, null, null, null, 0, 0, 0L, null, null, 4080);
            dnvjVar2.a = str5;
            dnvjVar2.b = dnvgVar322;
            dnvjVar2.g = null;
            dnvjVar2.f = 4;
            objI = i(dnvgVar322, dnvjVar2);
            if (objI != obj5) {
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Uri uri, fcxy fcxyVar) throws Throwable {
        dnvk dnvkVar;
        Object obj;
        if (fcxyVar instanceof dnvk) {
            dnvkVar = (dnvk) fcxyVar;
            int i = dnvkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnvkVar.d = i - Integer.MIN_VALUE;
            } else {
                dnvkVar = new dnvk(this, fcxyVar);
            }
        }
        Object objA = dnvkVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnvkVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            dncj dncjVar = this.e;
            doig doigVar = new doig(doid.a, "png");
            dnvkVar.a = uri;
            dnvkVar.d = 1;
            objA = dncjVar.a(doigVar, dnvkVar);
            obj = uri;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dnvkVar.a;
            fctl.b(objA);
            obj = obj2;
        }
        Context context = this.c;
        Uri uri2 = (Uri) objA;
        AssetFileDescriptor assetFileDescriptorA = ebsv.a(context, (Uri) obj, "r", ebsu.a("com.android.providers.telephony"));
        ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptorA != null ? assetFileDescriptorA.getParcelFileDescriptor() : null;
        AssetFileDescriptor assetFileDescriptorA2 = ebsv.a(context, uri2, "w", ebsu.c);
        ParcelFileDescriptor parcelFileDescriptor2 = assetFileDescriptorA2 != null ? assetFileDescriptorA2.getParcelFileDescriptor() : null;
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        try {
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor2);
            try {
                elec.a(autoCloseInputStream, autoCloseOutputStream);
                fczl.a(autoCloseOutputStream, null);
                fczl.a(autoCloseInputStream, null);
                return uri2;
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(dnvg dnvgVar, fcxy fcxyVar) throws Throwable {
        dnvo dnvoVar;
        if (fcxyVar instanceof dnvo) {
            dnvoVar = (dnvo) fcxyVar;
            int i = dnvoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnvoVar.c = i - Integer.MIN_VALUE;
            } else {
                dnvoVar = new dnvo(this, fcxyVar);
            }
        }
        Object obj = dnvoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnvoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dnwk dnwkVar = this.a;
            String str = dnvgVar.a;
            String str2 = dnvgVar.b;
            dnvoVar.c = 1;
            Object objC = dnwkVar.c.c("EmotifyDataService#addSticker", new dnvv(dnwkVar, str, str2, dnvgVar, null), dnvoVar);
            if (objC != fcylVar) {
                objC = fctx.a;
            }
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return true;
    }
}
