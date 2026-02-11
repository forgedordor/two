package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chbx implements chbv {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chbx(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r8 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chbv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(axcm axcmVar, awpx awpxVar, fcxy fcxyVar) throws Throwable {
        chbw chbwVar;
        if (fcxyVar instanceof chbw) {
            chbwVar = (chbw) fcxyVar;
            int i = chbwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbwVar.c = i - Integer.MIN_VALUE;
            } else {
                chbwVar = new chbw(this, fcxyVar);
            }
        }
        Object objA = chbwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chbwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            chcx chcxVar = new chcx(new chcp(axcmVar, awpxVar));
            cgxw cgxwVar = (cgxw) this.a.b();
            cgxy cgxyVar = cgxy.g;
            chbwVar.d = awpxVar;
            chbwVar.c = 1;
            objA = cgxwVar.a(cgxyVar, chcxVar, chbwVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            Uri uri = ((awmt) ((awmp) objA).d).j;
            return uri == null ? chcc.a : new chcd(new chbu(uri));
        }
        awpxVar = chbwVar.d;
        fctl.b(objA);
        if (((cgyg) objA).c - 1 != 0) {
            return chcc.a;
        }
        awnf awnfVar = (awnf) this.b.b();
        chbwVar.d = null;
        chbwVar.c = 2;
        objA = awnfVar.h(awpxVar, chbwVar);
    }
}
