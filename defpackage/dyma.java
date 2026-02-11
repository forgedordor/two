package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dyma extends pdk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pdk
    public final String a() {
        return "DELETE FROM `EducationState` WHERE `name` = ?";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pdk
    public final /* bridge */ /* synthetic */ void b(pjl pjlVar, Object obj) {
        String str = ((dylo) obj).a;
        if (str == null) {
            pjlVar.f(1);
        } else {
            pjlVar.g(1, str);
        }
    }
}
