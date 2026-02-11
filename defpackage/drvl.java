package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class drvl implements drvr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        drvo drvoVar = (drvo) drvp.a.get(getClass());
        String str = drvoVar != null ? drvoVar.a : "";
        return TextUtils.isEmpty(str) ? super.toString() : str;
    }

    @Override // defpackage.drvq
    public final /* synthetic */ void a() {
    }
}
