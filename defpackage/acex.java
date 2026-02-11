package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.gaia.signoutaccount.SignOutAccountArguments;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acex implements acen {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/gaia/signoutaccount/screen/SignOutAccountScreenUiAdapterImpl");
    public final fdjx b;
    public final SignOutAccountArguments c;
    public final accz d;
    public final afzc e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fdjx i;
    public final cgus j;
    public final fcsu k;
    public final fduf l;
    public final aaft m;
    private final cssf n;
    private final aofc o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acex(Context context, fdjx fdjxVar, SignOutAccountArguments signOutAccountArguments, accz acczVar, aaft aaftVar, afzc afzcVar, fcsu fcsuVar, fcsu fcsuVar2, aaft aaftVar2, cssf cssfVar, aofc aofcVar, fcsu fcsuVar3, fdjx fdjxVar2, cgus cgusVar, fcsu fcsuVar4) {
        context.getClass();
        fdjxVar.getClass();
        signOutAccountArguments.getClass();
        aaftVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        aaftVar2.getClass();
        cssfVar.getClass();
        aofcVar.getClass();
        fdjxVar2.getClass();
        fcsuVar4.getClass();
        this.b = fdjxVar;
        this.c = signOutAccountArguments;
        this.d = acczVar;
        this.m = aaftVar;
        this.e = afzcVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.n = cssfVar;
        this.o = aofcVar;
        this.h = fcsuVar3;
        this.i = fdjxVar2;
        this.j = cgusVar;
        this.k = fcsuVar4;
        this.l = fdvf.a(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        acer acerVar;
        String strP;
        if (fcxyVar instanceof acer) {
            acerVar = (acer) fcxyVar;
            int i = acerVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                acerVar.c = i - Integer.MIN_VALUE;
            } else {
                acerVar = new acer(this, fcxyVar);
            }
        }
        Object objC = acerVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = acerVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.o.a().b();
            eijuVarB.getClass();
            acerVar.c = 1;
            objC = fdxs.c(eijuVarB, acerVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        aoer aoerVar = (aoer) fcva.P((List) objC);
        if (aoerVar == null || (strP = aoerVar.p()) == null) {
            return null;
        }
        return this.n.d(strP);
    }
}
