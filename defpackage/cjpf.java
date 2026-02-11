package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjpf implements dggx, dggz, dggw, dgqr {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/provisioning/RcsProvisioningManagerKt");
    private final dgqp b;
    private final awzf c;
    private final awyu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjpf(dgqp dgqpVar, awzf awzfVar, awyu awyuVar) {
        this.b = dgqpVar;
        this.c = awzfVar;
        this.d = awyuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final dgid a(dggk dggkVar) {
        return this.b.a(dggkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final dgid b(String str) {
        return this.b.b(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    @fcsv
    public final dgid c(int i) {
        return this.b.c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final eiju d(int i) {
        return this.b.d(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final eiju e() {
        return this.b.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final eiju f(String str) {
        return this.b.f(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final ListenableFuture g() {
        return this.b.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggz
    public final Optional h(dggn dggnVar) {
        return this.b.h(dggnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggz
    @fcsv
    public final Optional i(String str) {
        return this.b.i(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggz
    public final Optional j(dggk dggkVar) {
        return this.b.j(dggkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggz
    @fcsv
    public final Optional k(int i) {
        return this.b.k(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggz
    @fcsv
    public final Optional l() {
        return this.b.l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dggx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        cjpd cjpdVar;
        if (fcxyVar instanceof cjpd) {
            cjpdVar = (cjpd) fcxyVar;
            int i = cjpdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjpdVar.c = i - Integer.MIN_VALUE;
            } else {
                cjpdVar = new cjpd(this, fcxyVar);
            }
        }
        Object objN = cjpdVar.a;
        Object obj = fcyl.a;
        int i2 = cjpdVar.c;
        if (i2 == 0) {
            fctl.b(objN);
            cjpdVar.d = axcmVar;
            cjpdVar.c = 1;
            objN = n(axcmVar, cjpdVar);
            if (objN == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = cjpdVar.d;
            fctl.b(objN);
        }
        if (objN != null) {
            return this.b.b((String) objN);
        }
        Objects.toString(axcmVar);
        throw new IllegalStateException("ProvisioningId is empty for myIdentityToken: ".concat(String.valueOf(axcmVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        cjpe cjpeVar;
        if (fcxyVar instanceof cjpe) {
            cjpeVar = (cjpe) fcxyVar;
            int i = cjpeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjpeVar.c = i - Integer.MIN_VALUE;
            } else {
                cjpeVar = new cjpe(this, fcxyVar);
            }
        }
        Object objG = cjpeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cjpeVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.c;
            cjpeVar.d = axcmVar;
            cjpeVar.c = 1;
            objG = awzfVar.g(axcmVar, cjpeVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = cjpeVar.d;
            fctl.b(objG);
        }
        Optional optionalE = this.d.a((awxn) objG).e();
        optionalE.getClass();
        Object objB = fdct.b(optionalE);
        if (((String) objB) == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "RcsProvisioning");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/provisioning/RcsProvisioningManagerKt", "getProvisioningId", 115, "RcsProvisioningManagerKt.kt")).t("ProvisioningId is empty for myIdentityToken: %s", axcmVar);
        }
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    @fcsv
    public final Set o() {
        return this.b.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final Set p() {
        return this.b.p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final void q(String str, dggv dggvVar, Executor executor) {
        this.b.q(str, dggvVar, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgqr
    public final void r(String str, dgid dgidVar) {
        this.b.r(str, dgidVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgqr
    public final void s(String str, Optional optional) {
        this.b.s(str, optional);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final void t(dggv dggvVar) {
        this.b.t(dggvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final boolean u(dggk dggkVar) {
        return this.b.u(dggkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final boolean v(String str) {
        return this.b.v(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final boolean w(int i) {
        return this.b.w(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dggw
    public final boolean x(int i) {
        return this.b.x(i);
    }
}
