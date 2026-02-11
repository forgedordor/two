package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agev implements afyw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyw
    public final /* bridge */ /* synthetic */ Object a(afzv afzvVar, fcxy fcxyVar) {
        return b(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        ageu ageuVar;
        if (fcxyVar instanceof ageu) {
            ageuVar = (ageu) fcxyVar;
            int i = ageuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ageuVar.c = i - Integer.MIN_VALUE;
            } else {
                ageuVar = new ageu(this, fcxyVar);
            }
        }
        Object obj = ageuVar.a;
        int i2 = ageuVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            new Intent("com.google.android.gms.accountsettings.action.VIEW_SETTINGS").setPackage("com.google.android.gms").putExtra("extra.screenId", 10763);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return fctx.a;
    }
}
