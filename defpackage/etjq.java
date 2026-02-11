package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etjq {
    public final etil a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etjq(etil etilVar) {
        this.a = etilVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ etin a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (etin) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(etjo etjoVar) {
        etil etilVar = this.a;
        etilVar.copyOnWrite();
        etin etinVar = (etin) etilVar.instance;
        etin etinVar2 = etin.a;
        etinVar.h = etjoVar;
        etinVar.b |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
    }
}
