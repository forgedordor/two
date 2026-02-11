package defpackage;

import android.net.Uri;
import android.util.Size;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wnf implements wms {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/converter/LocalImageConverter");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.wms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvr vvrVar, wmv wmvVar, String str, fcxy fcxyVar) throws Throwable {
        wne wneVar;
        dojr dojrVar;
        Object obj;
        Object obj2;
        amvx amvxVar;
        String str2;
        Object obj3;
        boolean zBooleanValue;
        Object obj4;
        amvx amvxVar2;
        vvr vvrVar2 = vvrVar;
        if (fcxyVar instanceof wne) {
            wneVar = (wne) fcxyVar;
            int i = wneVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wneVar.e = i - Integer.MIN_VALUE;
            } else {
                wneVar = new wne(this, fcxyVar);
            }
        }
        Object obj5 = wneVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = wneVar.e;
        if (i2 == 0) {
            fctl.b(obj5);
            dltd dltdVar = vvrVar2.a;
            if (!(dltdVar instanceof dojr)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            dojrVar = (dojr) dltdVar;
            String str3 = dojrVar.b;
            vvq vvqVar = vvrVar2.b;
            obj = vvqVar.c;
            obj2 = Uri.parse(str3);
            if (obj == null) {
                obj = obj2;
            }
            amvxVar = amvx.DISPLAY;
            if (!crtr.e()) {
                str2 = str;
                amvx amvxVar3 = amvxVar;
                String str4 = str2;
                String strA = dogh.a(dojrVar.a).a();
                obj.getClass();
                boolean z = dojrVar.g instanceof dmbx;
                if (true != z) {
                }
                wnv wnvVar = new wnv(strA, (Uri) obj, (Uri) (true != z ? null : obj2), new Size(dojrVar.d, dojrVar.e), str4, dojrVar.f, vvt.e(vvrVar2), z, vvrVar2.b.b, amvxVar3);
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/converter/LocalImageConverter", "convert", 58, "LocalImageConverter.kt")).I("MapiImageContent isResizable %s, saveToExternalStorage %b, with caption %b", Boolean.valueOf(wnvVar.a), Boolean.valueOf(wnvVar.b), Boolean.valueOf(str4 != null));
                return new wno(wnvVar, (Uri) obj2);
            }
            fdkf fdkfVar = vvqVar.e;
            if (fdkfVar == null) {
                str2 = str;
                obj3 = obj2;
                zBooleanValue = false;
                if (zBooleanValue) {
                    amvxVar = amvx.DISPLAY_AND_ALLOW_HIDING;
                }
                obj2 = obj3;
                amvx amvxVar32 = amvxVar;
                String str42 = str2;
                String strA2 = dogh.a(dojrVar.a).a();
                obj.getClass();
                boolean z2 = dojrVar.g instanceof dmbx;
                wnv wnvVar2 = new wnv(strA2, (Uri) obj, (Uri) (true != z2 ? null : obj2), new Size(dojrVar.d, dojrVar.e), str42, dojrVar.f, vvt.e(vvrVar2), z2, vvrVar2.b.b, amvxVar32);
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/converter/LocalImageConverter", "convert", 58, "LocalImageConverter.kt")).I("MapiImageContent isResizable %s, saveToExternalStorage %b, with caption %b", Boolean.valueOf(wnvVar2.a), Boolean.valueOf(wnvVar2.b), Boolean.valueOf(str42 != null));
                return new wno(wnvVar2, (Uri) obj2);
            }
            wneVar.f = vvrVar2;
            str2 = str;
            wneVar.g = str2;
            wneVar.h = dojrVar;
            wneVar.a = obj2;
            wneVar.i = amvxVar;
            wneVar.b = obj;
            wneVar.e = 1;
            Object objC = fdkfVar.c(wneVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj4 = obj2;
            obj5 = objC;
            amvxVar2 = amvxVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj6 = wneVar.b;
            amvxVar2 = wneVar.i;
            Object obj7 = wneVar.a;
            dojrVar = wneVar.h;
            String str5 = wneVar.g;
            vvr vvrVar3 = wneVar.f;
            fctl.b(obj5);
            str2 = str5;
            obj = obj6;
            vvrVar2 = vvrVar3;
            obj4 = obj7;
        }
        zBooleanValue = ((Boolean) obj5).booleanValue();
        amvxVar = amvxVar2;
        obj3 = obj4;
        if (zBooleanValue) {
        }
        obj2 = obj3;
        amvx amvxVar322 = amvxVar;
        String str422 = str2;
        String strA22 = dogh.a(dojrVar.a).a();
        obj.getClass();
        boolean z22 = dojrVar.g instanceof dmbx;
        if (true != z22) {
        }
        wnv wnvVar22 = new wnv(strA22, (Uri) obj, (Uri) (true != z22 ? null : obj2), new Size(dojrVar.d, dojrVar.e), str422, dojrVar.f, vvt.e(vvrVar2), z22, vvrVar2.b.b, amvxVar322);
        ekrw ekrwVarE22 = a.e();
        ekrwVarE22.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/converter/LocalImageConverter", "convert", 58, "LocalImageConverter.kt")).I("MapiImageContent isResizable %s, saveToExternalStorage %b, with caption %b", Boolean.valueOf(wnvVar22.a), Boolean.valueOf(wnvVar22.b), Boolean.valueOf(str422 != null));
        return new wno(wnvVar22, (Uri) obj2);
    }
}
