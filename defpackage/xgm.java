package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xgm implements xgc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/cameragallery/SelfieGifUiAdapterImpl");
    public final fdjx b;
    public final Context c;
    public final dmdo d;
    public final ahax e;
    public final dmcd f;
    public final fcsu g;
    public ahat h;
    public boolean i;
    public boolean j;
    public final zud k;
    private final fcyh l;
    private final crma m;
    private final afzc n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xgm(fdjx fdjxVar, fcyh fcyhVar, Context context, dmdo dmdoVar, ahax ahaxVar, dmcd dmcdVar, fcsu fcsuVar, crma crmaVar, afzc afzcVar, zud zudVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        context.getClass();
        dmdoVar.getClass();
        ahaxVar.getClass();
        fcsuVar.getClass();
        crmaVar.getClass();
        afzcVar.getClass();
        zudVar.getClass();
        this.b = fdjxVar;
        this.l = fcyhVar;
        this.c = context;
        this.d = dmdoVar;
        this.e = ahaxVar;
        this.f = dmcdVar;
        this.g = fcsuVar;
        this.m = crmaVar;
        this.n = afzcVar;
        this.k = zudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xgc
    public final Object a(int i, fcxy fcxyVar) {
        return fdin.a(this.l, new xgk(this, i, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (c(r8, com.google.android.apps.messaging.R.string.selfie_gif_camera_permission_denied_text, r0) != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        xgd xgdVar;
        if (fcxyVar instanceof xgd) {
            xgdVar = (xgd) fcxyVar;
            int i = xgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xgdVar.c = i - Integer.MIN_VALUE;
            } else {
                xgdVar = new xgd(this, fcxyVar);
            }
        }
        Object objF = xgdVar.a;
        Object obj = fcyl.a;
        int i2 = xgdVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objF);
            if (!this.m.e()) {
                afzc afzcVar = this.n;
                agff agffVar = new agff(crmc.CAMERA_PERMISSIONS);
                xgdVar.c = 1;
                objF = afzcVar.f(agffVar, xgdVar);
                if (objF != obj) {
                }
                return obj;
            }
            z = true;
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return Boolean.valueOf(z);
        }
        fctl.b(objF);
        if (((Boolean) objF).booleanValue()) {
            z = true;
        } else {
            Context context = this.c;
            xgdVar.c = 2;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(Context context, int i, fcxy fcxyVar) {
        Object objA = fdin.a(this.b.hE(), new xgl(context, i, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
