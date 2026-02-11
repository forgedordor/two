package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Telephony;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dndk {
    public static final fctc a = fctd.a(new fdae() { // from class: dncq
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            return ebsu.a("com.android.providers.telephony");
        }
    });
    public static final fctc b = fctd.a(new fdae() { // from class: dncr
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            return new dncy();
        }
    });
    public static final fctc c = fctd.a(new fdae() { // from class: dncs
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            return new dncx();
        }
    });
    public static final fctc d = fctd.a(new fdae() { // from class: dnct
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            return new dncw();
        }
    });
    public static final fctc e = fctd.a(new fdae() { // from class: dncu
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            return fcva.g("MOTOROLA", "LGE", "HUAWEI", "VIVO");
        }
    });
    public static final fctc f = fctd.a(new fdae() { // from class: dncv
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dndk.a;
            ebsu ebsuVar = ebsu.a;
            ebst ebstVar = new ebst();
            ebstVar.d();
            ebstVar.c();
            ebstVar.b((ebsz) dndk.b.a());
            ebstVar.b((ebsz) dndk.c.a());
            Iterator it = ((List) dndk.e.a()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (fdgn.j(Build.MANUFACTURER, (String) it.next(), true)) {
                    ebstVar.b((ebsz) dndk.d.a());
                    break;
                }
            }
            return ebstVar.a();
        }
    });
    public final Context g;
    private final fdjx h;
    private final fctc i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dndk(Context context, fdjx fdjxVar, final fcsu fcsuVar) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.g = context;
        this.h = fdjxVar;
        this.i = fctd.a(new fdae() { // from class: dncp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fctc fctcVar = dndk.a;
                Object objB = fcsuVar.b();
                objB.getClass();
                Boolean bool = (Boolean) fdct.a((Optional) objB, false);
                bool.booleanValue();
                return bool;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object h(Uri uri, fcxy fcxyVar) {
        return fdin.a(this.h.hE(), new dncz(uri, this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, fcxy fcxyVar) throws Throwable {
        dnda dndaVar;
        dndk dndkVar;
        Object obj;
        if (fcxyVar instanceof dnda) {
            dndaVar = (dnda) fcxyVar;
            int i = dndaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndaVar.d = i - Integer.MIN_VALUE;
            } else {
                dndaVar = new dnda(this, fcxyVar);
            }
        }
        Object objG = dndaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dndaVar.d;
        if (i2 == 0) {
            fctl.b(objG);
            dndaVar.e = this;
            dndaVar.a = uri;
            dndaVar.d = 1;
            objG = g(uri, dndaVar);
            if (objG != fcylVar) {
                dndkVar = this;
                obj = uri;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        Object obj2 = dndaVar.a;
        dndkVar = dndaVar.e;
        fctl.b(objG);
        obj = obj2;
        dndaVar.e = null;
        dndaVar.a = null;
        dndaVar.d = 2;
        Object objB = dndkVar.b((Uri) obj, (ebsu) objG, dndaVar);
        return objB == fcylVar ? fcylVar : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, ebsu ebsuVar, fcxy fcxyVar) throws Throwable {
        dndb dndbVar;
        if (fcxyVar instanceof dndb) {
            dndbVar = (dndb) fcxyVar;
            int i = dndbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndbVar.c = i - Integer.MIN_VALUE;
            } else {
                dndbVar = new dndb(this, fcxyVar);
            }
        }
        Object objA = dndbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dndbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.h.hE();
            dndc dndcVar = new dndc(this, uri, ebsuVar, null);
            dndbVar.c = 1;
            objA = fdin.a(fcyhVarHE, dndcVar, dndbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Uri uri, fcxy fcxyVar) throws Throwable {
        dndd dnddVar;
        dndk dndkVar;
        Object obj;
        if (fcxyVar instanceof dndd) {
            dnddVar = (dndd) fcxyVar;
            int i = dnddVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnddVar.d = i - Integer.MIN_VALUE;
            } else {
                dnddVar = new dndd(this, fcxyVar);
            }
        }
        Object objG = dnddVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnddVar.d;
        if (i2 == 0) {
            fctl.b(objG);
            dnddVar.e = this;
            dnddVar.a = uri;
            dnddVar.d = 1;
            objG = g(uri, dnddVar);
            if (objG != fcylVar) {
                dndkVar = this;
                obj = uri;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        Object obj2 = dnddVar.a;
        dndkVar = dnddVar.e;
        fctl.b(objG);
        obj = obj2;
        dnddVar.e = null;
        dnddVar.a = null;
        dnddVar.d = 2;
        Object objD = dndkVar.d((Uri) obj, (ebsu) objG, dnddVar);
        return objD == fcylVar ? fcylVar : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Uri uri, ebsu ebsuVar, fcxy fcxyVar) throws Throwable {
        dnde dndeVar;
        if (fcxyVar instanceof dnde) {
            dndeVar = (dnde) fcxyVar;
            int i = dndeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndeVar.c = i - Integer.MIN_VALUE;
            } else {
                dndeVar = new dnde(this, fcxyVar);
            }
        }
        Object objA = dndeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dndeVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.h.hE();
            dndf dndfVar = new dndf(this, uri, ebsuVar, null);
            dndeVar.c = 1;
            objA = fdin.a(fcyhVarHE, dndfVar, dndeVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Uri uri, fcxy fcxyVar) throws Throwable {
        dndg dndgVar;
        dndk dndkVar;
        Object obj;
        if (fcxyVar instanceof dndg) {
            dndgVar = (dndg) fcxyVar;
            int i = dndgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndgVar.d = i - Integer.MIN_VALUE;
            } else {
                dndgVar = new dndg(this, fcxyVar);
            }
        }
        Object objG = dndgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dndgVar.d;
        if (i2 == 0) {
            fctl.b(objG);
            dndgVar.e = this;
            dndgVar.a = uri;
            dndgVar.d = 1;
            objG = g(uri, dndgVar);
            if (objG != fcylVar) {
                dndkVar = this;
                obj = uri;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        Object obj2 = dndgVar.a;
        dndkVar = dndgVar.e;
        fctl.b(objG);
        obj = obj2;
        dndgVar.e = null;
        dndgVar.a = null;
        dndgVar.d = 2;
        Object objF = dndkVar.f((Uri) obj, (ebsu) objG, dndgVar);
        return objF == fcylVar ? fcylVar : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Uri uri, ebsu ebsuVar, fcxy fcxyVar) throws Throwable {
        dndh dndhVar;
        if (fcxyVar instanceof dndh) {
            dndhVar = (dndh) fcxyVar;
            int i = dndhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndhVar.c = i - Integer.MIN_VALUE;
            } else {
                dndhVar = new dndh(this, fcxyVar);
            }
        }
        Object objA = dndhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dndhVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarHE = this.h.hE();
            dndi dndiVar = new dndi(this, uri, ebsuVar, null);
            dndhVar.c = 1;
            objA = fdin.a(fcyhVarHE, dndiVar, dndhVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r7 != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Uri uri, fcxy fcxyVar) throws Throwable {
        dndj dndjVar;
        ebsu ebsuVar;
        if (fcxyVar instanceof dndj) {
            dndjVar = (dndj) fcxyVar;
            int i = dndjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dndjVar.c = i - Integer.MIN_VALUE;
            } else {
                dndjVar = new dndj(this, fcxyVar);
            }
        }
        Object objH = dndjVar.a;
        Object obj = fcyl.a;
        int i2 = dndjVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            if (((Boolean) this.i.a()).booleanValue()) {
                dndjVar.c = 1;
                objH = h(uri, dndjVar);
            } else {
                dndjVar.c = 2;
                objH = h(uri, dndjVar);
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objH);
            ebsu ebsuVar2 = fdbq.f(objH, this.g.getPackageName()) ? ebsu.c : (ebsu) f.a();
            ebsuVar2.getClass();
            return ebsuVar2;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objH);
        Context context = this.g;
        String str = (String) objH;
        if (fdbq.f(str, context.getPackageName())) {
            ebsuVar = ebsu.c;
        } else if (fdbq.f(str, "com.android.providers.telephony")) {
            if (Build.VERSION.SDK_INT >= 29 ? abo$$ExternalSyntheticApiModelOutline0.m(context.getSystemService(abo$$ExternalSyntheticApiModelOutline0.m42m())).isRoleHeld("android.app.role.SMS") : fdbq.f(Telephony.Sms.getDefaultSmsPackage(context), context.getApplicationContext().getPackageName())) {
                ebsuVar = (ebsu) a.a();
            }
        } else {
            ebsuVar = ebsu.a;
        }
        ebsuVar.getClass();
        return ebsuVar;
    }
}
