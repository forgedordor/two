package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.Telephony;
import com.android.vcard.VCardConfig;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cslz implements cslj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl");
    public final Context b;
    public final fcsu c;
    private final fdjx d;
    private final fcyh e;
    private final aqzb f;
    private final fcsu g;
    private final fcsu h;
    private final String i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cslz(Context context, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, aqzb aqzbVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        context.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        aqzbVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = context;
        this.d = fdjxVar;
        this.e = fcyhVar;
        this.c = fcsuVar;
        this.f = aqzbVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = "com.android.providers.telephony";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l(dhyt dhytVar) {
        return dhytVar != null && dhytVar.a.a == 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cslj
    public final Object a(Uri uri, fcxy fcxyVar) {
        return eicj.a(this.e, new csll(this, uri, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cslj
    public final Object b(Uri uri, fcxy fcxyVar) {
        return eicj.a(this.e, new cslq(this, uri, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cslj
    public final Object c(fcxy fcxyVar) {
        return eicj.a(this.e, new cslv(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final ParcelFileDescriptor d(Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor;
        eieu eieuVarH = eiiy.h("HaasProxyImpl.openImageFileDescriptor");
        try {
            Context context = this.b;
            if (bxlf.j(uri, context)) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "openImageFileDescriptor", 311, "HaasProxyImpl.kt")).q("Opening file from scratch space");
                parcelFileDescriptor = ParcelFileDescriptor.open(bxlf.h(uri, context), VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                parcelFileDescriptor.getClass();
            } else {
                parcelFileDescriptor = ebsv.a(context, uri, "r", e(uri)).getParcelFileDescriptor();
                parcelFileDescriptor.getClass();
            }
            fczl.a(eieuVarH, null);
            return parcelFileDescriptor;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarH, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ebsu e(Uri uri) {
        String string = uri.toString();
        string.getClass();
        String string2 = Telephony.Mms.CONTENT_URI.toString();
        string2.getClass();
        boolean zT = fdgn.t(string, string2);
        if (!this.f.a()) {
            return ebsu.a(zT ? this.i : "com.google.android.apps.messaging");
        }
        if (zT) {
            return ebsu.a(this.i);
        }
        if (fdbq.f(uri.getScheme(), "content")) {
            return ebsu.a("com.google.android.apps.messaging");
        }
        if (!fdbq.f(uri.getScheme(), "file")) {
            Objects.toString(uri);
            throw new UnsupportedOperationException("Unsupported URI format: ".concat(String.valueOf(uri)));
        }
        ebsu ebsuVar = ebsu.c;
        ebsuVar.getClass();
        return ebsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0025 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0111, code lost:
    
        if (r13 != r2) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0105 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:14:0x002f, B:51:0x0113, B:54:0x011c, B:47:0x00fd, B:49:0x0105), top: B:66:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Uri uri, fcxy fcxyVar) {
        cslm cslmVar;
        eieu eieuVarH;
        fdkf fdkfVarC;
        eieu eieuVar;
        cslz cslzVar;
        Object obj;
        cslz cslzVar2;
        eieu eieuVar2;
        eieu eieuVar3;
        if (fcxyVar instanceof cslm) {
            cslmVar = (cslm) fcxyVar;
            int i = cslmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cslmVar.d = i - Integer.MIN_VALUE;
            } else {
                cslmVar = new cslm(this, fcxyVar);
            }
        }
        Object objC = cslmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cslmVar.d;
        boolean z = false;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                cslzVar2 = cslmVar.e;
                eieu eieuVar4 = cslmVar.f;
                try {
                    fctl.b(objC);
                    obj = objC;
                    eieuVarH = eieuVar4;
                    Boolean boolValueOf = Boolean.valueOf(cslzVar2.l((dhyt) obj));
                    fczl.a(eieuVarH, null);
                    return boolValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    uri = eieuVar4;
                }
            } else if (i2 == 2) {
                ?? r12 = cslmVar.a;
                cslz cslzVar3 = cslmVar.e;
                eieu eieuVar5 = cslmVar.f;
                try {
                    fctl.b(objC);
                    fdkfVarC = r12;
                    eieuVar = eieuVar5;
                    cslzVar = cslzVar3;
                    eieuVar2 = eieuVar;
                    if (!cslzVar.l((dhyt) objC)) {
                        cslmVar.f = eieuVar;
                        cslmVar.e = null;
                        cslmVar.a = null;
                        cslmVar.d = 3;
                        objC = fdkfVarC.c(cslmVar);
                        eieuVar3 = eieuVar;
                    }
                    z = true;
                    uri = eieuVar2;
                } catch (Throwable th3) {
                    th = th3;
                    uri = eieuVar5;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieu eieuVar6 = cslmVar.f;
                fctl.b(objC);
                eieuVar3 = eieuVar6;
                eieuVar2 = eieuVar3;
                uri = eieuVar3;
                if (((Boolean) objC).booleanValue()) {
                    z = true;
                    uri = eieuVar2;
                }
            }
            try {
                throw th;
            } catch (Throwable th4) {
                fczl.a(uri, th);
                throw th4;
            }
        }
        fctl.b(objC);
        if (!eicg.b(cslmVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieuVarH = eiiy.h("HaasProxyImpl.classifyImageCore");
        try {
            Object objE = crtr.E.e();
            objE.getClass();
            if (((Boolean) objE).booleanValue()) {
                csnf csnfVar = (csnf) this.h.b();
                csnfVar.b.d(csnfVar.a, null, false);
            }
            String str = (String) crtr.M.e();
            str.getClass();
            if (str.length() == 0) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyImageCore", 110, "HaasProxyImpl.kt")).q("Skip test image check");
                cslmVar.f = eieuVarH;
                cslmVar.e = this;
                cslmVar.d = 1;
                Object objG = g(uri, cslmVar);
                if (objG != fcylVar) {
                    obj = objG;
                    cslzVar2 = this;
                    Boolean boolValueOf2 = Boolean.valueOf(cslzVar2.l((dhyt) obj));
                    fczl.a(eieuVarH, null);
                    return boolValueOf2;
                }
            } else {
                fdkfVarC = fdil.c(this.d, null, new csln(this, uri, str, null), 3);
                cslmVar.f = eieuVarH;
                cslmVar.e = this;
                cslmVar.a = fdkfVarC;
                cslmVar.d = 2;
                Object objG2 = g(uri, cslmVar);
                if (objG2 != fcylVar) {
                    objC = objG2;
                    eieuVar = eieuVarH;
                    cslzVar = this;
                    eieuVar2 = eieuVar;
                    if (!cslzVar.l((dhyt) objC)) {
                    }
                    z = true;
                    uri = eieuVar2;
                }
            }
            return fcylVar;
        } catch (Throwable th5) {
            th = th5;
            uri = eieuVarH;
        }
        Boolean boolValueOf3 = Boolean.valueOf(z);
        fczl.a(uri, null);
        return boolValueOf3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0035 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Uri uri, fcxy fcxyVar) throws Throwable {
        cslo csloVar;
        Exception e;
        eieu eieuVar;
        if (fcxyVar instanceof cslo) {
            csloVar = (cslo) fcxyVar;
            int i = csloVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csloVar.c = i - Integer.MIN_VALUE;
            } else {
                csloVar = new cslo(this, fcxyVar);
            }
        }
        Object obj = csloVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csloVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = csloVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e2) {
                    e = e2;
                    fcsu fcsuVar = this.g;
                    ((ains) fcsuVar.b()).c("Bugle.Spatula.Classification.Failure.Counts");
                    cczi ccziVar = crtr.a;
                    if (crtr.i().booleanValue()) {
                    }
                    if (((Boolean) ((cczi) crtr.N.get()).e()).booleanValue()) {
                    }
                    fczl.a(eieuVar, null);
                    return null;
                }
            }
            fctl.b(obj);
            if (!eicg.b(csloVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("HaasProxyImpl.classifyImageWithSafetyCore");
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyImageWithSafetyCore", 189, "HaasProxyImpl.kt")).q("Calling SafetyCore Image Classification");
                fcsu fcsuVar2 = this.g;
                ((ains) fcsuVar2.b()).c("Bugle.Spatula.Classification.Trigger.Counts");
                cczi ccziVar2 = crtr.a;
                if (crtr.i().booleanValue()) {
                    ((ains) fcsuVar2.b()).e("Bugle.Spatula.Classification.Counts", 1);
                }
                try {
                    long j = fdhi.a;
                    Object objE = crtr.K.e();
                    objE.getClass();
                    long jG = fdhk.g(((Number) objE).longValue(), fdhl.d);
                    cslp cslpVar = new cslp(this, uri, null);
                    csloVar.d = eieuVarH;
                    csloVar.c = 1;
                    Object objB = fdna.b(jG, cslpVar, csloVar);
                    if (objB == fcylVar) {
                        return fcylVar;
                    }
                    obj = objB;
                    eieuVar = eieuVarH;
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    eieuVar = eieuVarH;
                    fcsu fcsuVar3 = this.g;
                    ((ains) fcsuVar3.b()).c("Bugle.Spatula.Classification.Failure.Counts");
                    cczi ccziVar3 = crtr.a;
                    if (crtr.i().booleanValue()) {
                        ((ains) fcsuVar3.b()).e("Bugle.Spatula.Classification.Counts", k(e));
                    }
                    if (((Boolean) ((cczi) crtr.N.get()).e()).booleanValue()) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyImageWithSafetyCore", 220, "HaasProxyImpl.kt")).q("Image classification call failed.");
                    } else {
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleSpam");
                        ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyImageWithSafetyCore", 218, "HaasProxyImpl.kt")).q("Image classification call failed.");
                    }
                    fczl.a(eieuVar, null);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                uri = eieuVarH;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(uri, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Uri uri, fcxy fcxyVar) throws Throwable {
        cslr cslrVar;
        eieu eieuVar;
        cslz cslzVar;
        if (fcxyVar instanceof cslr) {
            cslrVar = (cslr) fcxyVar;
            int i = cslrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cslrVar.c = i - Integer.MIN_VALUE;
            } else {
                cslrVar = new cslr(this, fcxyVar);
            }
        }
        Object obj = cslrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cslrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(cslrVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("HaasProxyImpl.classifyVideoCore");
            try {
                cslrVar.e = eieuVarH;
                cslrVar.d = this;
                cslrVar.c = 1;
                Object objI = i(uri, cslrVar);
                if (objI == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
                obj = objI;
                cslzVar = this;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cslzVar = cslrVar.d;
            eieuVar = cslrVar.e;
            try {
                fctl.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(cslzVar.l((dhyt) obj));
        fczl.a(eieuVar, null);
        return boolValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0035 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:12:0x0030, B:34:0x00c2, B:36:0x00db, B:37:0x00e8, B:40:0x00fe, B:41:0x011b), top: B:55:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Uri uri, fcxy fcxyVar) throws Throwable {
        csls cslsVar;
        Exception e;
        eieu eieuVar;
        if (fcxyVar instanceof csls) {
            cslsVar = (csls) fcxyVar;
            int i = cslsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cslsVar.c = i - Integer.MIN_VALUE;
            } else {
                cslsVar = new csls(this, fcxyVar);
            }
        }
        Object obj = cslsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cslsVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = cslsVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e2) {
                    e = e2;
                    fcsu fcsuVar = this.g;
                    ((ains) fcsuVar.b()).c("Bugle.Spatula.Classification.Failure.Counts");
                    cczi ccziVar = crtr.a;
                    if (crtr.i().booleanValue()) {
                    }
                    if (((Boolean) ((cczi) crtr.N.get()).e()).booleanValue()) {
                    }
                    fczl.a(eieuVar, null);
                    return null;
                }
            }
            fctl.b(obj);
            if (!eicg.b(cslsVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("HaasProxyImpl.classifyVideoWithSafetyCore");
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyVideoWithSafetyCore", 236, "HaasProxyImpl.kt")).q("Calling SafetyCore Video Classification");
                fcsu fcsuVar2 = this.g;
                ((ains) fcsuVar2.b()).c("Bugle.Spatula.Classification.Trigger.Counts");
                cczi ccziVar2 = crtr.a;
                if (crtr.i().booleanValue()) {
                    ((ains) fcsuVar2.b()).e("Bugle.Spatula.Classification.Counts", 1);
                }
                try {
                    long j = fdhi.a;
                    Object objE = crtr.K.e();
                    objE.getClass();
                    long jG = fdhk.g(((Number) objE).longValue(), fdhl.d);
                    cslt csltVar = new cslt(this, uri, null);
                    cslsVar.d = eieuVarH;
                    cslsVar.c = 1;
                    Object objB = fdna.b(jG, csltVar, cslsVar);
                    if (objB == fcylVar) {
                        return fcylVar;
                    }
                    obj = objB;
                    eieuVar = eieuVarH;
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    eieuVar = eieuVarH;
                    fcsu fcsuVar3 = this.g;
                    ((ains) fcsuVar3.b()).c("Bugle.Spatula.Classification.Failure.Counts");
                    cczi ccziVar3 = crtr.a;
                    if (crtr.i().booleanValue()) {
                        ((ains) fcsuVar3.b()).e("Bugle.Spatula.Classification.Counts", k(e));
                    }
                    if (((Boolean) ((cczi) crtr.N.get()).e()).booleanValue()) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyVideoWithSafetyCore", 274, "HaasProxyImpl.kt")).q("Video classification call failed.");
                    } else {
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleSpam");
                        ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "classifyVideoWithSafetyCore", 272, "HaasProxyImpl.kt")).q("Video classification call failed.");
                    }
                    fczl.a(eieuVar, null);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                uri = eieuVarH;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(uri, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0033 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Uri uri, String str, fcxy fcxyVar) {
        cslw cslwVar;
        Exception e;
        eieu eieuVar;
        if (fcxyVar instanceof cslw) {
            cslwVar = (cslw) fcxyVar;
            int i = cslwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cslwVar.c = i - Integer.MIN_VALUE;
            } else {
                cslwVar = new cslw(this, fcxyVar);
            }
        }
        Object obj = cslwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cslwVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = cslwVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e2) {
                    e = e2;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                    ekrdVar.Z(eksk.FULL);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "isTestImage", 156, "HaasProxyImpl.kt")).q("check against test image failed.");
                    fczl.a(eieuVar, null);
                    return false;
                }
            }
            fctl.b(obj);
            if (!eicg.b(cslwVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("HaasProxyImpl.isTestImage");
            try {
                if (bxlf.j(uri, this.b)) {
                    fczl.a(eieuVarH, null);
                    return false;
                }
                try {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "isTestImage", 144, "HaasProxyImpl.kt")).q("checking against test image");
                    fcyh fcyhVar = this.e;
                    csly cslyVar = new csly(this, uri, str, null);
                    cslwVar.d = eieuVarH;
                    cslwVar.c = 1;
                    Object objA = eicj.a(fcyhVar, cslyVar, cslwVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    obj = objA;
                    eieuVar = eieuVarH;
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    eieuVar = eieuVarH;
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                    ekrdVar2.Z(eksk.FULL);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/spam/spatula/HaasProxyImpl", "isTestImage", 156, "HaasProxyImpl.kt")).q("check against test image failed.");
                    fczl.a(eieuVar, null);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                uri = eieuVarH;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(uri, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k(Throwable th) {
        if (!(th instanceof dcff)) {
            return th instanceof CancellationException ? 6 : 2;
        }
        if (((dcff) th).a.g != Status.f.g) {
            return 3;
        }
        try {
            return this.b.getPackageManager().getPackageInfo("com.google.android.safetycore", 0) == null ? 5 : 4;
        } catch (Throwable unused) {
            return 5;
        }
    }
}
