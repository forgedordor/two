package defpackage;

import android.net.Uri;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmmo extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ dmng c;
    final /* synthetic */ fdci d;
    final /* synthetic */ Uri e;
    final /* synthetic */ dmbx f;
    final /* synthetic */ boolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmmo(dmng dmngVar, fdci fdciVar, Uri uri, dmbx dmbxVar, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dmngVar;
        this.d = fdciVar;
        this.e = uri;
        this.f = dmbxVar;
        this.g = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmmo) c((dmri) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r10.k.fO(r1, r9) == r0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        if (r10.fO(r2, r9) == r0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5 A[PHI: r10
      0x00c5: PHI (r10v18 java.lang.Object) = (r10v15 java.lang.Object), (r10v0 java.lang.Object) binds: [B:40:0x00c3, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmri dmriVar;
        dmng dmngVar;
        Integer num;
        dmng dmngVar2;
        dmlw dmlwVar;
        dojw dojwVar;
        fdci fdciVar;
        Duration duration;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dmriVar = (dmri) this.b;
            if (dmriVar instanceof dmrg) {
                dmng dmngVar3 = this.c;
                dmlu dmluVar = dmlu.a;
                this.a = 1;
            } else {
                if (dmriVar instanceof dmrd) {
                    dmng dmngVar4 = this.c;
                    dmlv dmlvVar = dmlv.a;
                    this.b = dmriVar;
                    this.a = 2;
                    if (dmngVar4.k.fO(dmlvVar, this) != fcylVar) {
                        dmngVar = this.c;
                        dmngVar.f.p();
                        dmrd dmrdVar = (dmrd) dmriVar;
                        num = dmrdVar.a;
                        if (num != null) {
                            fdjx fdjxVar = dmngVar.e;
                            Uri uri = this.e;
                            dmbx dmbxVar = this.f;
                            fcyh fcyhVarHE = fdjxVar.hE();
                            dmmn dmmnVar = new dmmn(dmngVar, uri, dmbxVar, null);
                            this.b = null;
                            this.a = 3;
                            obj = fdin.a(fcyhVarHE, dmmnVar, this);
                            if (obj != fcylVar) {
                            }
                        }
                    }
                    return fcylVar;
                }
                ((ekrd) dmng.a.e().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/CameraManagerImpl$captureVideo$2", "invokeSuspend", 340, "CameraManagerImpl.kt")).t("Ignoring VideoRecordEvent %s", dmriVar);
            }
        } else if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                dmriVar = (dmri) this.b;
                fctl.b(obj);
                dmngVar = this.c;
                dmngVar.f.p();
                dmrd dmrdVar2 = (dmrd) dmriVar;
                num = dmrdVar2.a;
                if (num != null || num.intValue() == 0 || num.intValue() == 9 || num.intValue() == 2 || num.intValue() == 4) {
                    fdjx fdjxVar2 = dmngVar.e;
                    Uri uri2 = this.e;
                    dmbx dmbxVar2 = this.f;
                    fcyh fcyhVarHE2 = fdjxVar2.hE();
                    dmmn dmmnVar2 = new dmmn(dmngVar, uri2, dmbxVar2, null);
                    this.b = null;
                    this.a = 3;
                    obj = fdin.a(fcyhVarHE2, dmmnVar2, this);
                    if (obj != fcylVar) {
                        dmngVar2 = this.c;
                        dojw dojwVar2 = (dojw) obj;
                        dmlwVar = new dmlw(dojwVar2);
                        this.b = dojwVar2;
                        this.a = 4;
                        if (dmngVar2.k.fO(dmlwVar, this) != fcylVar) {
                        }
                    }
                } else {
                    fdue fdueVar = dmngVar.k;
                    dmlt dmltVar = new dmlt(dmrdVar2.b);
                    this.b = null;
                    this.a = 5;
                }
                return fcylVar;
            }
            if (i == 3) {
                fctl.b(obj);
                dmngVar2 = this.c;
                dojw dojwVar22 = (dojw) obj;
                dmlwVar = new dmlw(dojwVar22);
                this.b = dojwVar22;
                this.a = 4;
                if (dmngVar2.k.fO(dmlwVar, this) != fcylVar) {
                    dojwVar = dojwVar22;
                    fdciVar = this.d;
                    if (((vum) fdciVar.a) != null) {
                    }
                }
                return fcylVar;
            }
            if (i != 4) {
                fctl.b(obj);
                fdci fdciVar2 = this.d;
                if (((vum) fdciVar2.a) != null) {
                    fdciVar2.a = null;
                }
            } else {
                dojwVar = (dojw) this.b;
                fctl.b(obj);
                fdciVar = this.d;
                if (((vum) fdciVar.a) != null) {
                    boolean z = this.g;
                    dmng dmngVar5 = this.c;
                    if (z) {
                        duration = dmng.b;
                    } else {
                        duration = Duration.ZERO;
                        duration.getClass();
                    }
                    if (dmngVar5.n != null) {
                        dojwVar.getClass();
                        ((doju) dojwVar).g.plus(duration).getClass();
                    }
                    fdciVar.a = null;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dmmo dmmoVar = new dmmo(this.c, this.d, this.e, this.f, this.g, fcxyVar);
        dmmoVar.b = obj;
        return dmmoVar;
    }
}
