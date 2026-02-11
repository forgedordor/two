package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qsm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final qrs a(hox hoxVar) {
        return (qrs) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Context context, qrz qrzVar, String str, String str2, String str3, String str4, fcxy fcxyVar) throws Throwable {
        qsj qsjVar;
        String str5;
        String str6;
        Context context2;
        String str7;
        Object objA;
        Context context3;
        qnm qnmVar;
        String str8;
        Object objA2;
        if (fcxyVar instanceof qsj) {
            qsjVar = (qsj) fcxyVar;
            int i = qsjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qsjVar.d = i - Integer.MIN_VALUE;
            } else {
                qsjVar = new qsj(fcxyVar);
            }
        }
        Object objM = qsjVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = qsjVar.d;
        if (i2 == 0) {
            fctl.b(objM);
            qoo qooVarE = e(context, qrzVar, str4, false);
            if (qooVarE == null) {
                throw new IllegalArgumentException(a.h(qrzVar, "Unable to create parsing task for ", "."));
            }
            qsjVar.a = context;
            qsjVar.e = str;
            str5 = str2;
            qsjVar.f = str5;
            str6 = str3;
            qsjVar.b = str6;
            qsjVar.d = 1;
            fdiu fdiuVar = new fdiu(fcym.c(qsjVar), 1);
            fdiuVar.B();
            qooVarE.e(new qsf(fdiuVar));
            qooVarE.d(new qsg(fdiuVar));
            objM = fdiuVar.m();
            if (objM != fcylVar) {
                context2 = context;
                str7 = str;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qnm qnmVar2 = (qnm) qsjVar.a;
                fctl.b(objM);
                return qnmVar2;
            }
            qnmVar = (qnm) qsjVar.b;
            str8 = qsjVar.f;
            str5 = qsjVar.e;
            context3 = (Context) qsjVar.a;
            fctl.b(objM);
            qsjVar.a = qnmVar;
            qsjVar.e = null;
            qsjVar.f = null;
            qsjVar.b = null;
            qsjVar.d = 3;
            if (qnmVar.d.isEmpty()) {
                fdjq fdjqVar = fdkq.a;
                objA2 = fdin.a(fdzy.a, new qsh(qnmVar, context3, str5, str8, null), qsjVar);
                if (objA2 != fcylVar) {
                    objA2 = fctx.a;
                }
            } else {
                objA2 = fctx.a;
            }
            return objA2 != fcylVar ? fcylVar : qnmVar;
        }
        String str9 = (String) qsjVar.b;
        String str10 = qsjVar.f;
        String str11 = qsjVar.e;
        Context context4 = (Context) qsjVar.a;
        fctl.b(objM);
        str5 = str10;
        str7 = str11;
        str6 = str9;
        context2 = context4;
        qnm qnmVar3 = (qnm) objM;
        qsjVar.a = context2;
        qsjVar.e = str5;
        qsjVar.f = str6;
        qsjVar.b = qnmVar3;
        qsjVar.d = 2;
        if (qnmVar3.c.isEmpty()) {
            objA = fctx.a;
        } else {
            fdjq fdjqVar2 = fdkq.a;
            objA = fdin.a(fdzy.a, new qsi(qnmVar3, context2, str7, null), qsjVar);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
        }
        if (objA != fcylVar) {
            context3 = context2;
            qnmVar = qnmVar3;
            str8 = str6;
            qsjVar.a = qnmVar;
            qsjVar.e = null;
            qsjVar.f = null;
            qsjVar.b = null;
            qsjVar.d = 3;
            if (qnmVar.d.isEmpty()) {
            }
            if (objA2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String c(String str) {
        if (str == null || fdgn.H(str)) {
            return null;
        }
        return (str.length() <= 0 || !fdfv.d(str.charAt(fdgn.u(str)), '/', false)) ? str.concat("/") : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final qrs d(qrz qrzVar, hml hmlVar) {
        qrz qrzVar2;
        hmlVar.v(-1248473602);
        hmlVar.v(1849434622);
        Object objF = hmlVar.f();
        Object obj = hmk.a;
        if (objF == obj) {
            objF = new qsk(null);
            hmlVar.y(objF);
        }
        fdau fdauVar = (fdau) objF;
        hmlVar.o();
        Context context = (Context) hmlVar.e(AndroidCompositionLocals_androidKt.b);
        hmlVar.v(5004770);
        boolean zD = hmlVar.D(qrzVar);
        Object objF2 = hmlVar.f();
        if (zD || objF2 == obj) {
            Object hplVar = new hpl(new qrs(), hsi.a);
            hmlVar.y(hplVar);
            objF2 = hplVar;
        }
        hox hoxVar = (hox) objF2;
        hmlVar.o();
        hmlVar.v(-1633490746);
        boolean zD2 = hmlVar.D(qrzVar) | hmlVar.D("__LottieInternalDefaultCacheKey__");
        Object objF3 = hmlVar.f();
        if (zD2 || objF3 == obj) {
            objF3 = e(context, qrzVar, "__LottieInternalDefaultCacheKey__", true);
            hmlVar.y(objF3);
        }
        hmlVar.o();
        hmlVar.v(-1224400529);
        boolean zD3 = hmlVar.D(hoxVar) | hmlVar.F(fdauVar) | hmlVar.F(context) | hmlVar.F(qrzVar) | hmlVar.D(null) | hmlVar.D("fonts/") | hmlVar.D(".ttf") | hmlVar.D("__LottieInternalDefaultCacheKey__");
        Object objF4 = hmlVar.f();
        if (zD3 || objF4 == obj) {
            qrzVar2 = qrzVar;
            Object qslVar = new qsl(fdauVar, context, qrzVar2, hoxVar, null);
            hmlVar.y(qslVar);
            objF4 = qslVar;
        } else {
            qrzVar2 = qrzVar;
        }
        hmlVar.o();
        hob.f(qrzVar2, "__LottieInternalDefaultCacheKey__", (fdat) objF4, hmlVar);
        qrs qrsVarA = a(hoxVar);
        hmlVar.o();
        return qrsVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final qoo e(Context context, qrz qrzVar, final String str, boolean z) {
        if (qrzVar instanceof qrx) {
            return fdbq.f(str, "__LottieInternalDefaultCacheKey__") ? qnu.j(context, ((qrx) qrzVar).a) : qnu.k(context, ((qrx) qrzVar).a, str);
        }
        if (qrzVar instanceof qry) {
            if (fdbq.f(str, "__LottieInternalDefaultCacheKey__")) {
                throw null;
            }
            throw null;
        }
        if (qrzVar instanceof qrv) {
            if (z) {
                return null;
            }
            throw null;
        }
        if (qrzVar instanceof qrt) {
            return fdbq.f(str, "__LottieInternalDefaultCacheKey__") ? qnu.h(context, ((qrt) qrzVar).a) : qnu.i(context, ((qrt) qrzVar).a, str);
        }
        if (qrzVar instanceof qrw) {
            if (fdbq.f(str, "__LottieInternalDefaultCacheKey__")) {
                str = String.valueOf(((qrw) qrzVar).a.hashCode());
            }
            final String str2 = ((qrw) qrzVar).a;
            Map map = qnu.a;
            return qnu.g(str, new Callable() { // from class: qnp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Map map2 = qnu.a;
                    fffv fffvVar = new fffv(fffk.b(new ByteArrayInputStream(str2.getBytes())));
                    String[] strArr = qwn.a;
                    return qnu.d(new qwo(fffvVar), str);
                }
            });
        }
        if (!(qrzVar instanceof qru)) {
            throw new fctg();
        }
        context.getContentResolver();
        throw null;
    }
}
