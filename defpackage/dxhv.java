package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxhv extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ dxhw g;
    final /* synthetic */ pzs h;
    final /* synthetic */ int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxhv(dxhw dxhwVar, pzs pzsVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = dxhwVar;
        this.h = pzsVar;
        this.i = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxhv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e9 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:5:0x0013, B:33:0x00bd, B:35:0x00e9, B:45:0x014f, B:47:0x015b, B:48:0x015f, B:50:0x016c, B:51:0x0172, B:54:0x0178, B:55:0x017e, B:56:0x0184, B:58:0x0188, B:61:0x0191, B:62:0x0196, B:36:0x00f5, B:38:0x00f9, B:39:0x0112, B:41:0x0116, B:42:0x0131, B:44:0x0135, B:63:0x0197, B:64:0x019c), top: B:79:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:5:0x0013, B:33:0x00bd, B:35:0x00e9, B:45:0x014f, B:47:0x015b, B:48:0x015f, B:50:0x016c, B:51:0x0172, B:54:0x0178, B:55:0x017e, B:56:0x0184, B:58:0x0188, B:61:0x0191, B:62:0x0196, B:36:0x00f5, B:38:0x00f9, B:39:0x0112, B:41:0x0116, B:42:0x0131, B:44:0x0135, B:63:0x0197, B:64:0x019c), top: B:79:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:5:0x0013, B:33:0x00bd, B:35:0x00e9, B:45:0x014f, B:47:0x015b, B:48:0x015f, B:50:0x016c, B:51:0x0172, B:54:0x0178, B:55:0x017e, B:56:0x0184, B:58:0x0188, B:61:0x0191, B:62:0x0196, B:36:0x00f5, B:38:0x00f9, B:39:0x0112, B:41:0x0116, B:42:0x0131, B:44:0x0135, B:63:0x0197, B:64:0x019c), top: B:79:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016c A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:5:0x0013, B:33:0x00bd, B:35:0x00e9, B:45:0x014f, B:47:0x015b, B:48:0x015f, B:50:0x016c, B:51:0x0172, B:54:0x0178, B:55:0x017e, B:56:0x0184, B:58:0x0188, B:61:0x0191, B:62:0x0196, B:36:0x00f5, B:38:0x00f9, B:39:0x0112, B:41:0x0116, B:42:0x0131, B:44:0x0135, B:63:0x0197, B:64:0x019c), top: B:79:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0172 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:5:0x0013, B:33:0x00bd, B:35:0x00e9, B:45:0x014f, B:47:0x015b, B:48:0x015f, B:50:0x016c, B:51:0x0172, B:54:0x0178, B:55:0x017e, B:56:0x0184, B:58:0x0188, B:61:0x0191, B:62:0x0196, B:36:0x00f5, B:38:0x00f9, B:39:0x0112, B:41:0x0116, B:42:0x0131, B:44:0x0135, B:63:0x0197, B:64:0x019c), top: B:79:0x0013 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Bundle bundle;
        Throwable th;
        Object obj2;
        Object obj3;
        dxml dxmlVar;
        int length;
        eifp eifpVar;
        Object obj4;
        eifp eifpVar2;
        Object obj5;
        boolean z;
        Object qamVar;
        fcyl fcylVar = fcyl.a;
        if (this.f != 0) {
            Object obj6 = this.e;
            obj2 = this.d;
            obj3 = this.c;
            Object obj7 = this.b;
            Object obj8 = this.a;
            try {
                fctl.b(obj);
                dxmlVar = obj6;
                obj5 = obj7;
                eifpVar2 = obj8;
                dxft dxftVar = (dxft) obj;
                eksp ekspVar = dxhw.a;
                String packageName = ((dxhw) obj5).b.getPackageName();
                packageName.getClass();
                Object objB = ((dxhw) obj5).e.b();
                objB.getClass();
                dxtx dxtxVar = (dxtx) objB;
                dxftVar.getClass();
                obj2.getClass();
                obj3.getClass();
                z = dxftVar instanceof dxfx;
                if (!z) {
                    dxhw.a.o().D("Job finished successfully. Job ID: '%s', key: '%s'", obj2, obj3);
                } else if (dxftVar instanceof dxls) {
                    ((eksl) ((eksl) dxhw.a.h()).g(((dxls) dxftVar).a)).D("Job finished with auth token recoverable failure. Job ID: '%s', key: '%s'", obj2, obj3);
                } else if (dxftVar instanceof dxfw) {
                    ((eksl) ((eksl) dxhw.a.j()).g(((dxfw) dxftVar).a())).D("Job finished with permanent failure. Job ID: '%s', key: '%s'", obj2, obj3);
                } else {
                    if (!(dxftVar instanceof dxfz)) {
                        throw new fctg();
                    }
                    ((eksl) ((eksl) dxhw.a.j()).g(((dxfz) dxftVar).a())).D("Job finished with transient failure. Job ID: '%s', key: '%s'", obj2, obj3);
                }
                int i = Build.VERSION.SDK_INT;
                String strE = dxftVar.e();
                int iK = dxftVar.k();
                dxtxVar.b(packageName, i, (String) obj3, strE, iK != 0 ? dxfr.a(iK) : "");
                boolean zG = dxmlVar.g();
                if (!z) {
                    qamVar = new qao();
                } else if (dxftVar instanceof dxfz) {
                    qamVar = zG ? new qan() : new qam();
                } else {
                    if (!(dxftVar instanceof dxfw)) {
                        throw new fctg();
                    }
                    qamVar = new qam();
                }
                fczl.a(eifpVar2, null);
                return qamVar;
            } catch (Throwable th2) {
                th = th2;
                obj4 = obj7;
                eifpVar = obj8;
                ((eksl) ((eksl) dxhw.a.j()).g(th)).D("Job failed with exception. Job ID: '%s', key: '%s'", obj2, obj3);
                ((dxtx) ((dxhw) obj4).e.b()).b(((dxhw) obj4).b.getPackageName(), Build.VERSION.SDK_INT, (String) obj3, "EXCEPTION", "UNCAUGHT_EXCEPTION");
                qam qamVar2 = new qam();
                fczl.a(eifpVar, null);
                return qamVar2;
            }
        }
        fctl.b(obj);
        dxhw dxhwVar = this.g;
        pzs pzsVar = this.h;
        int i2 = this.i;
        eifp eifpVarA = dxhwVar.d.a("GnpWorker");
        try {
            String strD = pzsVar.d("com.google.android.libraries.notifications.platform.JOB_ID");
            if (strD == null) {
                strD = "";
            }
            String strD2 = pzsVar.d("com.google.android.libraries.notifications.platform.JOB_KEY");
            pzsVar.getClass();
            byte[] bArrG = pzsVar.g("com.google.android.libraries.notifications.platform.WORKER_PARAMS");
            if (bArrG == null || (length = bArrG.length) == 0) {
                bundle = new Bundle();
            } else {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArrG, 0, length);
                parcelObtain.setDataPosition(0);
                parcelObtain.getClass();
                bundle = new Bundle();
                bundle.readFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
            if (strD2 == null) {
                ((eksl) dxhw.a.i()).t("Job key is null. Job ID: %s.", strD);
                qam qamVar3 = new qam();
                fczl.a(eifpVarA, null);
                return qamVar3;
            }
            dxml dxmlVar2 = (dxml) dxhwVar.c.get(strD2);
            if (dxmlVar2 == null) {
                ((eksl) dxhw.a.i()).D("Failed to find job, is it injected?. Job ID: %s, Job key: %s.", strD, strD2);
                qam qamVar4 = new qam();
                fczl.a(eifpVarA, null);
                return qamVar4;
            }
            bundle.putInt("com.google.android.libraries.notifications.platform.JOB_RETRY_COUNT", i2);
            try {
                this.a = eifpVarA;
                this.b = dxhwVar;
                this.c = strD2;
                this.d = strD;
                this.e = dxmlVar2;
                this.f = 1;
                obj = dxmlVar2.d(bundle, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                obj2 = strD;
                obj3 = strD2;
                dxmlVar = dxmlVar2;
                obj5 = dxhwVar;
                eifpVar2 = eifpVarA;
                dxft dxftVar2 = (dxft) obj;
                eksp ekspVar2 = dxhw.a;
                String packageName2 = ((dxhw) obj5).b.getPackageName();
                packageName2.getClass();
                Object objB2 = ((dxhw) obj5).e.b();
                objB2.getClass();
                dxtx dxtxVar2 = (dxtx) objB2;
                dxftVar2.getClass();
                obj2.getClass();
                obj3.getClass();
                z = dxftVar2 instanceof dxfx;
                if (!z) {
                }
                int i3 = Build.VERSION.SDK_INT;
                String strE2 = dxftVar2.e();
                int iK2 = dxftVar2.k();
                dxtxVar2.b(packageName2, i3, (String) obj3, strE2, iK2 != 0 ? dxfr.a(iK2) : "");
                boolean zG2 = dxmlVar.g();
                if (!z) {
                }
                fczl.a(eifpVar2, null);
                return qamVar;
            } catch (Throwable th3) {
                th = th3;
                obj2 = strD;
                obj3 = strD2;
                obj4 = dxhwVar;
                eifpVar = eifpVarA;
                ((eksl) ((eksl) dxhw.a.j()).g(th)).D("Job failed with exception. Job ID: '%s', key: '%s'", obj2, obj3);
                ((dxtx) ((dxhw) obj4).e.b()).b(((dxhw) obj4).b.getPackageName(), Build.VERSION.SDK_INT, (String) obj3, "EXCEPTION", "UNCAUGHT_EXCEPTION");
                qam qamVar22 = new qam();
                fczl.a(eifpVar, null);
                return qamVar22;
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxhv(this.g, this.h, this.i, fcxyVar);
    }
}
