package defpackage;

import android.content.Context;
import android.content.Intent;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tof implements bzmy {
    public final autx a;
    public final fcsu b;
    private final cgbn c;
    private final Optional d;
    private final Optional e;
    private final aurx f;
    private final Context g;
    private final fdjx h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tof(cgbn cgbnVar, Optional optional, Optional optional2, aurx aurxVar, autx autxVar, fcsu fcsuVar, Context context, fdjx fdjxVar) {
        cgbnVar.getClass();
        optional.getClass();
        aurxVar.getClass();
        autxVar.getClass();
        fcsuVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        this.c = cgbnVar;
        this.d = optional;
        this.e = optional2;
        this.f = aurxVar;
        this.a = autxVar;
        this.b = fcsuVar;
        this.g = context;
        this.h = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        toe toeVar;
        auml aumlVar;
        Optional optional;
        if (fcxyVar instanceof toe) {
            toeVar = (toe) fcxyVar;
            int i = toeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                toeVar.c = i - Integer.MIN_VALUE;
            } else {
                toeVar = new toe(this, fcxyVar);
            }
        }
        Object objC = toeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = toeVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarF = this.f.f();
            toeVar.c = 1;
            objC = fdxs.c(eijuVarF, toeVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aumlVar = toeVar.d;
            fctl.b(objC);
            auml aumlVar2 = (auml) objC;
            if (cpyl.a() || !(((Boolean) cpyl.q.e()).booleanValue() || (((Boolean) ((cczi) cqaa.a.get()).e()).booleanValue() && aurw.f(aumlVar) && !aurw.f(aumlVar2)))) {
                optional = this.d;
                if (optional.isPresent()) {
                    Intent intentC = tlz.c(this.g);
                    intentC.putExtra("CMS_FEATURE_KEY", cpyb.MULTI_DEVICE.d);
                    this.c.p(intentC);
                }
            } else {
                Optional optional2 = this.e;
                if (optional2.isPresent()) {
                    Intent intentA = ((tly) optional2.get()).a();
                    intentA.putExtra("CMS_FEATURE_KEY", cpyb.BACKUP_AND_RESTORE.d);
                    this.c.p(intentA);
                }
            }
            return fctx.a;
        }
        fctl.b(objC);
        auml aumlVar3 = (auml) objC;
        eiju eijuVarR = this.f.r();
        toeVar.d = aumlVar3;
        toeVar.c = 2;
        Object objC2 = fdxs.c(eijuVarR, toeVar);
        if (objC2 != fcylVar) {
            aumlVar = aumlVar3;
            objC = objC2;
            auml aumlVar22 = (auml) objC;
            if (cpyl.a()) {
                optional = this.d;
                if (optional.isPresent()) {
                }
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzmy
    public final eiju b(int i) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new tod(this, i, null));
    }
}
